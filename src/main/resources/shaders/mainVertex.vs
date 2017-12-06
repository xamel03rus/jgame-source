#version 400

layout (location=0) in vec3 position;
layout (location=1) in vec2 texCoord;
layout (location=2) in vec3 normal;

out vec2 outTexCoord;
out float outSelected;
out vec3 surfaceNormal;
out vec3 toLightVector;
out vec3 toCameraVector;

uniform mat4 modelSpace;
uniform mat4 viewSpace;
uniform mat4 projectionSpace;
uniform float selectedInstance;
uniform vec3 lightPosition;

void main()
{
    outSelected = selectedInstance;

    vec4 worldPosition = modelSpace * vec4(position, 1.0);

    gl_Position = projectionSpace * viewSpace * worldPosition;
    surfaceNormal = ( modelSpace * vec4(normal,0.0)).xyz;
    toLightVector = lightPosition - worldPosition.xyz;
    toCameraVector = (inverse(viewSpace) * vec4(0.0, 0.0, 0.0, 1.0)).xyz - worldPosition.xyz;
    outTexCoord = texCoord;
}
