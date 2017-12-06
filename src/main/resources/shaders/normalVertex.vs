#version 410

layout (location=0) in vec3 position;
layout (location=1) in vec2 texCoord;
layout (location=2) in vec3 normal;

out Data{
    vec3 normal;
    vec4 position;
} vdata;

void main(){
    vdata.position = vec4(position,1.0);
    vdata.normal = normal;
}
