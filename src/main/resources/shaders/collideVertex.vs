#version 400

layout (location=0) in vec3 position;

uniform mat4 modelSpace;
uniform mat4 viewSpace;
uniform mat4 projectionSpace;

void main()
{
    gl_Position = vec4(position, 1.0);
}
