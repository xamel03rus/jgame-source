#version 400

layout (location=0) in vec2 position;
layout (location=1) in vec2 textureCoord;

out vec2 outTextureCoord;

uniform mat4 GUISpace;

void main()
{
    gl_Position = GUISpace * vec4(position,0.0,1.0);
    outTextureCoord = textureCoord;
}