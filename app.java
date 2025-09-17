<!DOCTYPE html>
<html lang="pt">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Bioética</title>
    <style>
        /* Definindo a fonte e o estilo geral do corpo */
        body {
            font-family: Arial, sans-serif;
            line-height: 1.6;
            background-color: #f4f4f4;
            margin: 0;
            padding: 0;
            color: #333;
        }

        /* Estilo para o cabeçalho */
        header {
            background-color: #3c8d99;
            color: white;
            padding: 20px;
            text-align: center;
        }

        header h1 {
            font-size: 2.5em;
            margin: 0;
        }

        header p {
            font-size: 1.2em;
        }

        /* Estilo para as seções */
        section {
            padding: 20px;
            margin: 20px;
            background-color: white;
            border-radius: 8px;
            box-shadow: 0 2px 5px rgba(0, 0, 0, 0.1);
        }

        section h2 {
            color: #3c8d99;
        }

        section ul {
            list-style-type: none;
            padding: 0;
        }

        section ul li {
            padding: 10px;
            border-bottom: 1px solid #ddd;
        }

        section ul li:last-child {
            border-bottom: none;
        }

        /* Estilo para o rodapé */
        footer {
            background-color: #3c8d99;
            color: white;
            text-align: center;
            padding: 10px;
            position: fixed;
            width: 100%;
            bottom: 0;
        }

        footer p {
            margin: 0;
        }

        /* Botão estilizado */
        .btn {
            background-color: #3c8d99;
            color: white;
            padding: 10px 20px;
            border: none;
            border-radius: 5px;
            cursor: pointer;
            font-size: 1em;
            transition: background-color 0.3s ease;
        }

        .btn:hover {
            background-color: #2c6f7e;
        }

        /* Link estilizado */
        a {
            color: #3c8d99;
            text-decoration: none;
        }

        a:hover {
            text-decoration: underline;
        }
    </style>
</head>
<body>

    <header>
        <h1>Bioética</h1>
        <p>Exploração das questões éticas relacionadas à vida, saúde e biotecnologia.</p>
    </header>

    <section>
        <h2>O que é Bioética?</h2>
        <p>A bioética é uma área interdisciplinar que trata das questões éticas relacionadas à vida humana, à saúde e aos avanços das ciências biológicas e médicas. Ela busca estabelecer princípios para decisões morais em contextos como a medicina, biotecnologia e pesquisa científica.</p>
    </section>

    <section>
        <h2>Principais Áreas de Estudo</h2>
        <ul>
            <li><strong>Pesquisa Biomédica:</strong> Ética em torno da experimentação científica, consentimento informado e direitos dos participantes.</li>
            <li><strong>Reprodução e Genética:</strong> Discussões sobre fertilização in vitro, manipulação genética, clonagem e direitos reprodutivos.</li>
            <li><strong>Direitos Reprodutivos:</strong> Aborto, eutanásia e o direito à morte digna.</li>
            <li><strong>Distribuição de Recursos de Saúde:</strong> Acesso equitativo a tratamentos médicos e políticas públicas de saúde.</li>
            <li><strong>Ética Ambiental e Direitos dos Animais:</strong> Questões sobre a preservação ambiental, bem-estar dos animais e práticas biotecnológicas.</li>
        </ul>
    </section>

    <section>
        <h2>Princípios Fundamentais da Bioética</h2>
        <ul>
            <li><strong>Autonomia:</strong> O direito do paciente ou sujeito de pesquisa a tomar decisões informadas sobre sua vida e saúde.</li>
            <li><strong>Beneficência:</strong> A obrigação de agir em benefício dos outros, promovendo o bem-estar.</li>
            <li><strong>Não Maleficência:</strong> O princípio de evitar causar dano, buscando a segurança e o cuidado do paciente.</li>
            <li><strong>Justiça:</strong> Garantir que os recursos de saúde e os benefícios das pesquisas sejam distribuídos de forma justa e equitativa.</li>
        </ul>
        <button class="btn" onclick="mostrarMensagem()">Clique para saber mais</button>
    </section>

    <section>
        <h2>Desafios Contemporâneos em Bioética</h2>
        <ul>
            <li><strong>Edição Genética:</strong> O uso de tecnologias como CRISPR levanta questões sobre os limites da intervenção genética no ser humano.</li>
            <li><strong>Inteligência Artificial na Medicina:</strong> A utilização de IA em diagnósticos e tratamentos médicos gera questões sobre privacidade e responsabilidade.</li>
            <li><strong>Pandemias e Saúde Pública:</strong> Como equilibrar os direitos individuais e coletivos em situações de crise sanitária.</li>
            <li><strong>Medicina Personalizada:</strong> A personalização do tratamento médico com base em características genéticas e seus impactos sociais.</li>
        </ul>
        <p>Quer saber mais sobre os desafios? <a href="javascript:void(0);" onclick="mostrarDesafios()">Clique aqui!</a></p>
    </section>

    <footer>
        <p>&copy; 2025 Bioética - Todos os direitos reservados.</p>
    </footer>

    <script>
        // Função para exibir um alerta
        function mostrarMensagem() {
            alert('A bioética é essencial para guiarmos os avanços da ciência de maneira ética e responsável!');
        }

        // Função para mostrar um alerta sobre os desafios da bioética
        function mostrarDesafios() {
            alert('Os desafios contemporâneos em bioética envolvem temas como edição genética, IA na medicina, e questões de saúde pública.');
        }
    </script>

</body>
</html>
