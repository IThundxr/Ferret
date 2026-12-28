#version 450

layout(std430) readonly buffer TestColor {
    vec4 color;
};

layout(location = 0) out vec4 fragColor;

void main() {
    fragColor = color;
}