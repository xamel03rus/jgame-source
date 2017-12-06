#version 400

layout (location=0) in vec2 position;

out vec2 outTextureCoord;

uniform mat4 GUISpace;

void main()
{
    gl_Position = GUISpace * vec4(position,0.0,1.0);
    outTextureCoord = vec2((position.x + 1.0) / 2.0, 1 - (position.y + 1.0) / 2.0);
}