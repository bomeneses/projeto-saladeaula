package com.projeto.saladeaula;

import com.jogamp.opengl.GLProfile;
import com.jogamp.opengl.GLCapabilities;
import com.jogamp.opengl.util.FPSAnimator;
import com.jogamp.newt.opengl.GLWindow;
import com.jogamp.newt.event.WindowAdapter;
import com.jogamp.newt.event.WindowEvent;
import com.jogamp.newt.event.KeyAdapter;
import com.jogamp.newt.event.KeyEvent;

/**
 * Ponto de entrada da aplicação.
 * Responsável por configurar a janela nativa NEWT (GLWindow), instanciar a câmera e o cenário,
 * e gerenciar o loop de renderização (FPSAnimator).
 */
public class Main {

    public static void main(String[] args) {
        // 1. Configura o perfil do OpenGL (GL2)
        GLProfile profile = GLProfile.get(GLProfile.GL2);
        GLCapabilities capabilities = new GLCapabilities(profile);

        // 2. Cria a janela nativa NEWT
        GLWindow window = GLWindow.create(capabilities);
        window.setTitle("Projeto A3 - Sala de Aula 3D (JOGL / NEWT)");
        window.setSize(800, 600);
        window.setResizable(true);
        window.setVisible(true);

        // 3. Instancia os módulos principais
        Camera camera = new Camera();
        Cenario cenario = new Cenario(camera);

        // 4. Associa o cenário (GLEventListener) à janela
        window.addGLEventListener(cenario);

        // 5. Adiciona o escutador de eventos de teclado (NEWT KeyListener)
        window.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                camera.atualizarTecla(e.getKeyCode(), true);
            }

            @Override
            public void keyReleased(KeyEvent e) {
                camera.atualizarTecla(e.getKeyCode(), false);
            }
        });

        // 6. Configura o fechamento limpo da janela ao clicar no 'X'
        window.addWindowListener(new WindowAdapter() {
            @Override
            public void windowDestroyNotify(WindowEvent e) {
                System.exit(0);
            }
        });

        // 7. Inicia o loop de renderização contínuo a 60 FPS
        FPSAnimator animator = new FPSAnimator(window, 60, true);
        animator.start();
    }
}
