cmake_minimum_required(VERSION 3.18.1)
project("hook")
add_library(hook SHARED native_hook.cpp)
target_link_libraries(hook android log)
