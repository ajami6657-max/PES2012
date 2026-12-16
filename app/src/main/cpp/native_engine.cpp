#include <jni.h>
#include <string>
#include <vulkan/vulkan.h>

extern "C" JNIEXPORT jstring JNICALL
Java_com_ajami_pes2012_MainActivity_nativeBuildInfo(JNIEnv* env, jobject) {
    uint32_t version = VK_API_VERSION_1_0;
    const VkResult result = vkEnumerateInstanceVersion(&version);
    std::string info = "Native C++ engine foundation\nABI: arm64-v8a\n";
    if (result == VK_SUCCESS) {
        info += "Vulkan loader: available\n";
        info += "Vulkan API: " + std::to_string(VK_VERSION_MAJOR(version)) + "." +
                std::to_string(VK_VERSION_MINOR(version)) + "." +
                std::to_string(VK_VERSION_PATCH(version));
    } else {
        info += "Vulkan loader: unavailable (OpenGL ES fallback required)";
    }
    return env->NewStringUTF(info.c_str());
}
