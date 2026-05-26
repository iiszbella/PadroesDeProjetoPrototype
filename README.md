Atividade da disciplina de Padrões de Projeto – Prototype  
O projeto desenvolvido aplica o padrão Prototype em um cenário de configurações de usuário, simulando a clonagem de perfis com preferências salvas. 
A ideia central é demonstrar como o Prototype permite criar novos objetos a partir da cópia de um protótipo existente, evitando a necessidade de instanciar manualmente todos os atributos novamente.

No modelo proposto, a classe Usuario funciona como o protótipo principal, contendo informações como identificação, nome e preferências.
A classe Preferencias representa os dados de configuração do usuário (tema, idioma e notificações), sendo também clonável.
O método clone() em Usuario garante uma cópia profunda, clonando não apenas os atributos básicos, mas também o objeto Preferencias, assegurando que cada instância seja independente.

Escolhi o cenário de configurações de usuário porque ele reflete bem a lógica do Prototype: ao criar novos perfis semelhantes, o sistema pode reaproveitar um modelo inicial e apenas ajustar pequenas diferenças.
O uso do Prototype torna o código mais organizado, reduz a complexidade da criação de objetos e garante flexibilidade para manutenção e expansão.

Diagrama UML - https://drive.google.com/file/d/1pXx3bGM81uzK9DcqSqrim3Hx2Mm7e-6G/view?usp=sharing
