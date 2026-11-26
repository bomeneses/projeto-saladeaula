package com.projeto.saladeaula;

import com.jogamp.opengl.GL2;
import com.jogamp.newt.event.KeyEvent;

/**
 * Gerencia a posição e a rotação da câmera/observador no espaço 3D,
 * com movimentação vetorial fluida (estilo FPS) e limites de colisão ajustados
 * para permitir aproximação total de todos os elementos (lousa, paredes, chão e teto).
 */
public class Camera {

    // Coordenadas de translação do mundo no espaço 3D
    // (posX = -Cx, posY = -Cy, posZ = -Cz)
    private float posX = 0.0f;
    private float posY = 0.4f;   // Altura inicial dos olhos (~1.6m acima do chão)
    private float posZ = -1.0f;  // Posição inicial no fundo da sala
    private float rotX = 0.0f;
    private float rotY = 0.0f;

    // Estados das teclas (pressionada/solta)
    private boolean keyW = false;
    private boolean keyS = false;
    private boolean keyA = false;
    private boolean keyD = false;
    private boolean keyQ = false;
    private boolean keyE = false;
    private boolean keyUp = false;
    private boolean keyDown = false;
    private boolean keyLeft = false;
    private boolean keyRight = false;

    // Velocidades ajustadas para navegação suave e realista
    private final float speed = 0.05f;      // Velocidade de caminhada
    private final float rotSpeed = 0.8f;    // Sensibilidade de rotação suave

    /**
     * Atualiza a posição e rotação da câmera com base na direção atual da visão.
     * Controles WASD:
     *   W -> Avançar na direção da visão (em direção à lousa ao olhar de frente)
     *   S -> Recuar na direção oposta da visão
     *   A -> Mover para a esquerda (strafe left)
     *   D -> Mover para a direita (strafe right)
     */
    public void processarEntrada() {
        // Converte a rotação horizontal (Y) para radianos
        float radY = (float) Math.toRadians(rotY);

        // Movimentação vetorial baseada no ângulo da visão
        if (keyW) {
            posX += (float) Math.sin(radY) * speed;
            posZ += (float) Math.cos(radY) * speed;
        }
        if (keyS) {
            posX -= (float) Math.sin(radY) * speed;
            posZ -= (float) Math.cos(radY) * speed;
        }
        // A = Esquerda
        if (keyA) {
            posX += (float) Math.cos(radY) * speed;
            posZ -= (float) Math.sin(radY) * speed;
        }
        // D = Direita
        if (keyD) {
            posX -= (float) Math.cos(radY) * speed;
            posZ += (float) Math.sin(radY) * speed;
        }

        // Elevação vertical (Q = subir em direção ao teto, E = agachar em direção ao chão)
        if (keyQ) posY -= speed;
        if (keyE) posY += speed;

        // Rotação da visão com as setas (Sensibilidade suave)
        if (keyLeft)  rotY -= rotSpeed;
        if (keyRight) rotY += rotSpeed;
        if (keyUp)    rotX -= rotSpeed;
        if (keyDown)  rotX += rotSpeed;

        // Limita a inclinação vertical para a câmera não "girar de ponta-cabeça"
        rotX = Math.max(-80.0f, Math.min(80.0f, rotX));

        // --- LIMITES DE COLISÃO / FRONTEIRA DA SALA DE AULA ---
        // Dimensões do ambiente no mundo 3D:
        // Paredes laterais: X de -6.0 (esquerda) a +6.0 (direita) -> posX de -5.4 a +5.4
        // Parede frontal (lousa): Z = -10.0 | Parede traseira: Z = +2.0
        //   -> posZ vai de -1.5 (perto da parede traseira) até +9.4 (bem próximo da lousa!)
        // Chão: Y = -2.0 | Teto: Y = +3.0
        //   -> posY vai de -2.4 (perto do teto) até +1.6 (bem próximo do chão)
        posX = Math.max(-5.4f, Math.min(5.4f, posX));
        posY = Math.max(-2.4f, Math.min(1.6f, posY));
        posZ = Math.max(-1.5f, Math.min(9.4f, posZ));
    }

    /**
     * Aplica as transformações geométricas da câmera na matriz do OpenGL.
     */
    public void aplicarTransformacao(GL2 gl) {
        gl.glRotatef(rotX, 1.0f, 0.0f, 0.0f);
        gl.glRotatef(rotY, 0.0f, 1.0f, 0.0f);
        gl.glTranslatef(posX, posY, posZ);
    }

    /**
     * Atualiza o estado da tecla usando rule switch (Java 14+).
     */
    public void atualizarTecla(int keyCode, boolean pressionada) {
        switch (keyCode) {
            case KeyEvent.VK_W     -> keyW = pressionada;
            case KeyEvent.VK_S     -> keyS = pressionada;
            case KeyEvent.VK_A     -> keyA = pressionada;
            case KeyEvent.VK_D     -> keyD = pressionada;
            case KeyEvent.VK_Q     -> keyQ = pressionada;
            case KeyEvent.VK_E     -> keyE = pressionada;
            case KeyEvent.VK_UP    -> keyUp = pressionada;
            case KeyEvent.VK_DOWN  -> keyDown = pressionada;
            case KeyEvent.VK_LEFT  -> keyLeft = pressionada;
            case KeyEvent.VK_RIGHT -> keyRight = pressionada;
            default -> {}
        }
    }

    // Getters
    public float getPosX() { return posX; }
    public float getPosY() { return posY; }
    public float getPosZ() { return posZ; }
    public float getRotX() { return rotX; }
    public float getRotY() { return rotY; }
}
