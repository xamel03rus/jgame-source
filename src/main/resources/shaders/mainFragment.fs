#version 400

in vec2 outTexCoord;
in float outSelected;
in vec3 surfaceNormal;
in vec3 toLightVector;
in vec3 toCameraVector;

out vec4 fragColor;

struct Material {
    float shineDamper;
    float reflectivity;
    vec4 color;
    int hasTexture;
};

uniform sampler2D sampler;
uniform vec3 lightColor;
uniform Material material;

vec4 color;

void setupColor(Material material, vec2 textCoord)
{
    if (material.hasTexture == 1)
    {
        color = texture(sampler, textCoord);
    }
    else
    {
        color = material.color;
    }
}

void main()
{
    vec3 unitNormal = normalize(surfaceNormal);
    vec3 unitLightVector = normalize(toLightVector);
    vec3 unitToCameraVector = normalize(toCameraVector);
    vec3 lightDirection = -unitLightVector;
    vec3 reflectedLightDirection = reflect(lightDirection,unitNormal);

    float nDotl = dot(unitNormal,unitLightVector);
    float brightness = max(nDotl,0.2);
    vec3 diffuse = brightness * lightColor;

    float specularFactor = dot(reflectedLightDirection,unitToCameraVector);
    specularFactor = max(specularFactor, 0.0);
    float dampedFactor = pow(specularFactor,material.shineDamper);
    vec3 finalSpecular = dampedFactor * lightColor;

    setupColor(material, outTexCoord);

    fragColor = vec4(diffuse,1.0) * color + vec4(finalSpecular,1.0);

    if ( outSelected > 0 ) {
        fragColor = vec4(fragColor.x, fragColor.y, 1, 1);
    }
}