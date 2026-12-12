# Clínica Psicopedagógica | Etapa 6

Abra a pasta que contém pom.xml no NetBeans com JDK 17 ou superior. Execute o projeto (F6) e selecione clinica.Main se solicitado. O console deve mostrar dez linhas iniciadas por OK. Uma falha interrompe a execução.

O exemplo usa dados fictícios em memória. Para integrar o cadastro a outra interface, construa Paciente com uma LocalDate e chame CadastroPaciente.cadastrar. Para persistir no banco da clínica, forneça PacientesJdbc com um DataSource configurado externamente, driver MySQL no aplicativo e tabela Paciente do desktop. O banco gera o identificador.

A camada de entrada converte datas brasileiras. O domínio e a aplicação não dependem de Swing, HTTP ou JDBC.
