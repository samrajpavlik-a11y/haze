#version 330

uniform sampler2D InSampler;
in vec2 texCoord;
out vec4 fragColor;

void main() {
    vec4 c = texture(InSampler, texCoord);
    float gray = dot(c.rgb, vec3(0.2126, 0.7152, 0.0722));
    fragColor = vec4(clamp(mix(vec3(gray), c.rgb, 200.0 / 100.0), 0.0, 1.0), 1.0);
}
