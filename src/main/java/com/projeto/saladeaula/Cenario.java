package com.projeto.saladeaula;

import com.jogamp.opengl.GL2;
import com.jogamp.opengl.GLAutoDrawable;
import com.jogamp.opengl.GLEventListener;

import com.projeto.saladeaula.objetos.ArCondicionado;
import com.projeto.saladeaula.objetos.CadeiraProfessor;
import com.projeto.saladeaula.objetos.CarteiraAluno;
import com.projeto.saladeaula.objetos.Chao;
import com.projeto.saladeaula.objetos.Computador;
import com.projeto.saladeaula.objetos.MesaProfessor;
import com.projeto.saladeaula.objetos.Paredes;
import com.projeto.saladeaula.objetos.Porta;
import com.projeto.saladeaula.objetos.Projetor;
import com.projeto.saladeaula.objetos.QuadroBranco;
import com.projeto.saladeaula.objetos.Teto;

public class Cenario implements GLEventListener {

    private final Camera camera;

    // Instâncias das partes da sala de aula
    private Chao chao;
    private Paredes paredes;
    private Teto teto;
    private QuadroBranco quadroBranco;
    private Porta porta;
    private Projetor projetor;
    private ArCondicionado arCondicionado;
    private MesaProfessor mesaProfessor;
    private CadeiraProfessor cadeiraProfessor;
    private CarteiraAluno carteiraAluno;
    private Computador computador;

    public Cenario(Camera camera) {
        this.camera = camera;
    }

    @Override
    public void init(GLAutoDrawable drawable) {
        GL2 gl = drawable.getGL().getGL2();

        // Cor de fundo ambiente
        gl.glClearColor(0.05f, 0.05f, 0.08f, 1.0f);

        // Habilita teste de profundidade 3D (Z-Buffer)
        gl.glEnable(GL2.GL_DEPTH_TEST);

        // Inicializa todos os objetos da sala de aula
        chao = new Chao();
        paredes = new Paredes();
        teto = new Teto();
        quadroBranco = new QuadroBranco();
        porta = new Porta();
        projetor = new Projetor();
        arCondicionado = new ArCondicionado();
        mesaProfessor = new MesaProfessor();
        cadeiraProfessor = new CadeiraProfessor();
        carteiraAluno = new CarteiraAluno();
        computador = new Computador();
    }

    @Override
    public void dispose(GLAutoDrawable drawable) {
        // Liberação de recursos nativos se necessário
    }

    @Override
    public void display(GLAutoDrawable drawable) {
        GL2 gl = drawable.getGL().getGL2();

        // Processa entradas do teclado e atualiza a câmera com trava de colisão
        camera.processarEntrada();

        // Limpa os buffers de cor e profundidade
        gl.glClear(GL2.GL_COLOR_BUFFER_BIT | GL2.GL_DEPTH_BUFFER_BIT);
        gl.glLoadIdentity();

        // Aplica as transformações da câmera (posição e rotação)
        camera.aplicarTransformacao(gl);

        // --- RENDERIZAÇÃO DOS ELEMENTOS DA SALA DE AULA ---
        if (chao != null) chao.desenhar(gl);
        if (paredes != null) paredes.desenhar(gl); // Inclui a 4ª parede traseira
        if (teto != null) teto.desenhar(gl);
        if (quadroBranco != null) quadroBranco.desenhar(gl);
        if (porta != null) porta.desenhar(gl);
        if (projetor != null) projetor.desenhar(gl);
        if (arCondicionado != null) arCondicionado.desenhar(gl);
        if (mesaProfessor != null) mesaProfessor.desenhar(gl);
        if (cadeiraProfessor != null) cadeiraProfessor.desenhar(gl);
        if (computador != null) computador.desenhar(gl);

        // --- RENDERIZAÇÃO DAS CARTEIRAS DOS ALUNOS ---
        // 4 colunas (X) x 5 fileiras (Z) = 20 carteiras universitárias organizadas
        if (carteiraAluno != null) {
            float[] colunasX = {-4.0f, -1.5f, 1.0f, 3.5f};
            float[] fileirasZ = {-5.2f, -3.7f, -2.2f, -0.7f, 0.8f};

            for (float posX : colunasX) {
                for (float posZ : fileirasZ) {
                    carteiraAluno.desenhar(gl, posX, posZ);
                }
            }
        }
    }

    @Override
    public void reshape(GLAutoDrawable drawable, int x, int y, int width, int height) {
        GL2 gl = drawable.getGL().getGL2();

        if (height <= 0) {
            height = 1;
        }
        float aspect = (float) width / (float) height;

        gl.glViewport(0, 0, width, height);

        gl.glMatrixMode(GL2.GL_PROJECTION);
        gl.glLoadIdentity();

        float fov = 45.0f;
        float zNear = 0.1f;
        float zFar = 100.0f;
        float fh = (float) Math.tan(fov / 360.0 * Math.PI) * zNear;
        float fw = fh * aspect;

        gl.glFrustum(-fw, fw, -fh, fh, zNear, zFar);

        gl.glMatrixMode(GL2.GL_MODELVIEW);
        gl.glLoadIdentity();
    }
}
