#include <jni.h>
#include <string>
#include <vector>
#include <vulkan/vulkan.h>

namespace {
std::string vulkanDeviceInfo() {
    std::string info = "Native C++ engine foundation\nABI: arm64-v8a\n";
    uint32_t loaderVersion = VK_API_VERSION_1_0;
    const auto enumerateVersion =
            reinterpret_cast<PFN_vkEnumerateInstanceVersion>(
                    vkGetInstanceProcAddr(VK_NULL_HANDLE, "vkEnumerateInstanceVersion"));
    if (enumerateVersion != nullptr &&
        enumerateVersion(&loaderVersion) == VK_SUCCESS) {
        info += "Vulkan loader: available\n";
    } else {
        info += "Vulkan loader: 1.0-compatible entry point\n";
    }
    info += "Loader API: " + std::to_string(VK_VERSION_MAJOR(loaderVersion)) + "." +
            std::to_string(VK_VERSION_MINOR(loaderVersion)) + "." +
            std::to_string(VK_VERSION_PATCH(loaderVersion)) + "\n";

    VkApplicationInfo appInfo{};
    appInfo.sType = VK_STRUCTURE_TYPE_APPLICATION_INFO;
    appInfo.pApplicationName = "PES2012 Native";
    appInfo.applicationVersion = VK_MAKE_VERSION(0, 1, 0);
    appInfo.pEngineName = "PES2012";
    appInfo.engineVersion = VK_MAKE_VERSION(0, 1, 0);
    appInfo.apiVersion = VK_API_VERSION_1_0;

    VkInstanceCreateInfo createInfo{};
    createInfo.sType = VK_STRUCTURE_TYPE_INSTANCE_CREATE_INFO;
    createInfo.pApplicationInfo = &appInfo;

    VkInstance instance = VK_NULL_HANDLE;
    const VkResult createResult = vkCreateInstance(&createInfo, nullptr, &instance);
    if (createResult != VK_SUCCESS) {
        info += "Vulkan instance: unavailable (error " +
                std::to_string(static_cast<int>(createResult)) + ")";
        return info;
    }

    uint32_t deviceCount = 0;
    VkResult result = vkEnumeratePhysicalDevices(instance, &deviceCount, nullptr);
    if (result != VK_SUCCESS || deviceCount == 0) {
        info += "Physical GPU: not detected";
        vkDestroyInstance(instance, nullptr);
        return info;
    }

    std::vector<VkPhysicalDevice> devices(deviceCount);
    result = vkEnumeratePhysicalDevices(instance, &deviceCount, devices.data());
    if (result != VK_SUCCESS) {
        info += "Physical GPU: enumeration failed";
        vkDestroyInstance(instance, nullptr);
        return info;
    }

    bool graphicsQueueFound = false;
    for (const VkPhysicalDevice device : devices) {
        VkPhysicalDeviceProperties properties{};
        vkGetPhysicalDeviceProperties(device, &properties);

        uint32_t queueCount = 0;
        vkGetPhysicalDeviceQueueFamilyProperties(device, &queueCount, nullptr);
        std::vector<VkQueueFamilyProperties> queues(queueCount);
        vkGetPhysicalDeviceQueueFamilyProperties(device, &queueCount, queues.data());

        bool hasGraphicsQueue = false;
        for (const auto& queue : queues) {
            if (queue.queueCount > 0 &&
                (queue.queueFlags & VK_QUEUE_GRAPHICS_BIT) != 0) {
                hasGraphicsQueue = true;
                break;
            }
        }

        if (hasGraphicsQueue) {
            info += "GPU: ";
            info += properties.deviceName;
            info += "\nGPU type: ";
            info += properties.deviceType == VK_PHYSICAL_DEVICE_TYPE_INTEGRATED_GPU
                    ? "integrated"
                    : properties.deviceType == VK_PHYSICAL_DEVICE_TYPE_DISCRETE_GPU
                    ? "discrete"
                    : "other";
            info += "\nGPU API: " +
                    std::to_string(VK_VERSION_MAJOR(properties.apiVersion)) + "." +
                    std::to_string(VK_VERSION_MINOR(properties.apiVersion)) + "." +
                    std::to_string(VK_VERSION_PATCH(properties.apiVersion));
            info += "\nGraphics queue: available";
            graphicsQueueFound = true;
            break;
        }
    }

    if (!graphicsQueueFound) {
        info += "Graphics queue: unavailable";
    }
    vkDestroyInstance(instance, nullptr);
    return info;
}
}  // namespace

extern "C" JNIEXPORT jstring JNICALL
Java_com_ajami_pes2012_MainActivity_nativeBuildInfo(JNIEnv* env, jobject) {
    const std::string info = vulkanDeviceInfo();
    return env->NewStringUTF(info.c_str());
}
