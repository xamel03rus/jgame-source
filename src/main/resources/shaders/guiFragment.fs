#version 400

in vec2 outTextureCoord;

out vec4 fragColor;

uniform sampler2D sampler;

void main()
{
    fragColor = texture(sampler, outTextureCoord);
}