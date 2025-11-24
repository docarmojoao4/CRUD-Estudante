package com.example.crudcurso.controller;

import com.example.crudcurso.dao.EstudanteDao;
import com.example.crudcurso.model.Estudante;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;

import java.net.URL;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;

public class EstudanteController implements Initializable {

    @FXML
    private Button bt_deletar;

    @FXML
    private Button bt_editar;

    @FXML
    private Button bt_salvar;

    @FXML
    private RadioButton rb_f;

    @FXML
    private RadioButton rb_m;

    @FXML
    private ToggleGroup sexo;

    @FXML
    private TableColumn tc_id;

    @FXML
    private TableColumn tc_idade;

    @FXML
    private TableColumn tc_nome;

    @FXML
    private TableColumn tc_sexo;

    @FXML
    private TextField tf_idade;

    @FXML
    private TextField tf_nome;

    @FXML
    private TableView tv_estudante;


    Estudante estudante = new Estudante();
    EstudanteDao estudanteDao = new EstudanteDao();

    private List<Estudante> todosEstudantes;
    private ObservableList<Estudante> estudanteObservableList;


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        prepararListaTabela();
        ocultarBotoes();
    }

    @FXML
    public void salvar(ActionEvent event){
        if(validador()) {
            estudante.setNome(tf_nome.getText().toString());
            estudante.setIdade(Integer.valueOf(tf_idade.getText().toString()));

            if (rb_m.isSelected()) {
                estudante.setSexo("Masculino");
            }

            if (rb_f.isSelected()) {
                estudante.setSexo("Feminino");
            }
            estudanteDao.inserir(estudante);
            prepararListaTabela();
            limpar();
            System.out.println("Estudante salvo com sucesso!");
        }
    }

    public boolean validador(){
        StringBuffer mensagem = new StringBuffer();

        if(tf_nome.getText().trim().equals("")){
            mensagem.append("O campo nome é obrigatório!\n");
        }if(tf_idade.getText().trim().equals("")){
            mensagem.append("O campo idade é obrigatório!");
        }

        if(mensagem.length() > 0){
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setHeaderText("ERRO!");

            alert.setContentText(mensagem.toString());

            alert.show();

            return false;
        }else{
            return true;
        }

    }

    void prepararListaTabela(){

        tc_id.setCellValueFactory(new PropertyValueFactory<>("id"));
        tc_nome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        tc_sexo.setCellValueFactory(new PropertyValueFactory<>("sexo"));
        tc_idade.setCellValueFactory(new PropertyValueFactory<>("idade"));

        todosEstudantes = estudanteDao.buscarTodos();

        estudanteObservableList = FXCollections.observableList(todosEstudantes);

        tv_estudante.setItems(estudanteObservableList);

    }

    void limpar(){
        tf_nome.setText("");
        tf_idade.setText("");
    }

    void ocultarBotoes(){
        this.bt_salvar.setDisable(false);
        this.bt_editar.setDisable(true);
        this.bt_deletar.setDisable(true);
    }

    @FXML
    void preencherCampos(MouseEvent event){
       estudante = (Estudante) tv_estudante.getSelectionModel().getSelectedItem();

       if(estudante != null){
            bt_deletar.setDisable(false);
           bt_salvar.setDisable(true);
           bt_editar.setDisable(false);
           //bt_deletar.setVisible(true);

           tf_nome.setText(estudante.getNome());
           tf_idade.setText(String.valueOf(estudante.getIdade()));

           if(estudante.getSexo().equals("masculino")){
               rb_m.setSelected(true);
           }else if(estudante.getSexo().equals("feminino")){
               rb_f.setSelected(true);
           }
       }
    }

    @FXML
    void editar(){
        if(validador()){
            estudante.setNome(tf_nome.getText().toString());
            estudante.setIdade(Integer.valueOf(tf_idade.getText().toString()));

        if(rb_m.isSelected()){
            estudante.setSexo("masculino");
        }
        if(rb_f.isSelected()){
            estudante.setSexo("feminino");
        }

        estudanteDao.editar(estudante,estudante.getId());
        prepararListaTabela();
        limpar();

        bt_salvar.setDisable(true);
        bt_editar.setDisable(false);
        }
    }

    @FXML
    void deletar(){
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("ATENÇÃO!");
        alert.setContentText("Tem certeza de que deseja deletar este estudante?");
        Optional<ButtonType> result = alert.showAndWait();

        if(result.get() == ButtonType.OK){
            estudanteDao.apagar(estudante.getId());
            prepararListaTabela();
            limpar();
        }


    }

    @FXML
    void mostranome(ActionEvent event) {

        String nome = tf_nome.getText().toString();
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Alterações Salvas!");
        alert.setHeaderText("Parabéns");
        alert.setContentText(nome);
        alert.show();
    }

    @FXML
    void voltar(MouseEvent event){
        prepararListaTabela();
        limpar();
        ocultarBotoes();
    }
}
