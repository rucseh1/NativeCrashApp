#include <jni.h>
#include <cstdlib>

extern "C"
JNIEXPORT void JNICALL
Java_com_example_backtracecrashdemo_MainActivity_crashNative(JNIEnv*, jobject) {
    //int* ptr = nullptr;
    //*ptr = 10; // native crash
    abort();
}