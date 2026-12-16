#include <jni.h>
#include <string>
#include <vulkan/vulkan.h>

extern "C" JNIEXPORT jstring JNICALL
Java_com_ajami_pes2012_MainActivity_nativeBuildInfo(JNIEnv* env, jobject) {
    uint32_t version = VK_API_VERSION_1_0;
    std::string info = "Native C++ engine foundation\nABI: arm64-v8a\n";

    // Resolve the Vulkan 1.1 entry point dynamically. Some Android Vulkan
    // loader link stubs do not export vkEnumerateInstanceVersion directly.
    const auto enumerateVersion =
            reinterpret_cast<PFN_vkEnumerateInstanceVersion>(
                    vkGetInstanceProcAddr(VK_NULL_HANDLE, "vkEnumerateInstanceVersion"));

    if (enumerateVersion != nullptr &&
        enumerateVersion(&version) == VK_SUCCESS) {
        info += "Vulkan loader: available\n";
    } else {
        // Vulkan 1.0 implementations do not expose vkEnumerateInstanceVersion.
        info += "Vulkan loader: entry point unavailable; minimum API 1.0 assumed\n";
    }

    info += "Vulkan API: " + std::to_string(VK_VERSION_MAJOR(version)) + "." +
            std::to_string(VK_VERSION_MINOR(version)) + "." +
            std::to_string(VK_VERSION_PATCH(version));
    return env->NewStringUTF(info.c_str());
}
