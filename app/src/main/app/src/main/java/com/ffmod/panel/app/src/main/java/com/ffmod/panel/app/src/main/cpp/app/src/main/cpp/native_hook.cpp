#include <jni.h>
#include <android/log.h>
#define LOGI(...) __android_log_print(ANDROID_LOG_INFO, "FFPanel", __VA_ARGS__)
extern "C" JNIEXPORT void JNICALL Java_com_ffmod_panel_ModService_initHook(JNIEnv *e, jobject t) { LOGI("Hook init"); }
extern "C" JNIEXPORT void JNICALL Java_com_ffmod_panel_ModService_toggleAimbot(JNIEnv *e, jobject t, jboolean s) { LOGI("Aimbot: %d", s); }
