#version 410

layout(triangles) in;
layout(line_strip, max_vertices = 3) out;

uniform mat4 modelSpace;
uniform mat4 viewSpace;
uniform mat4 projectionSpace;

in Data{
    vec3 normal;
    vec4 position;
} vdata[3];

out Data{
    vec3 color;
} gdata;

void main(){
    vec4 middle = (vdata[0].position + vdata[1].position + vdata[2].position)/3;
    middle.w = 1.0;
    vec3 normal = normalize((vdata[0].normal + vdata[1].normal + vdata[2].normal)/3);

    mat4 mvp = projectionSpace * viewSpace * modelSpace;

    gl_Position = mvp * middle;
    gdata.color = vec3(1,0,0);
    EmitVertex();

    gl_Position = mvp * (middle + vec4(normal*0.4, 0));
    gdata.color = vec3(0,1,0);
    EmitVertex();

    EndPrimitive();
}
