package silicon_heads;

import java.net.URL;
import java.rmi.server.RemoteObjectInvocationHandler;
import java.time.LocalDate;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.converter.DefaultStringConverter;
import javafx.util.converter.IntegerStringConverter;
import javafx.util.converter.LocalDateStringConverter;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.*;

import javax.sound.midi.*;

public class guiController {

	@FXML
	private Rectangle key0;
	@FXML
	private Rectangle key1;
	@FXML
	private Rectangle key2;
	@FXML
	private Rectangle key3;
	@FXML
	private Rectangle key4;
	@FXML
	private Rectangle key5;
	@FXML
	private Rectangle key6;
	@FXML
	private Rectangle key7;
	@FXML
	private Rectangle key8;
	@FXML
	private Rectangle key9;
	@FXML
	private Rectangle key10;
	@FXML
	private Rectangle key11;

	private Synthesizer synthesizer;
	private MidiChannel channel;

	@FXML
	public void initialize() {

		try {
			synthesizer = MidiSystem.getSynthesizer();
			synthesizer.open();

			channel = synthesizer.getChannels()[0];

		} catch (MidiUnavailableException e) {
			e.printStackTrace();
			return;
		}

		Rectangle[] keys = {
			key0, key1, key2, key3, key4, key5, key6, key7, key8, key9, key10, key11
		};
		
		// order is white keys first, then black keys
		// because black keys have to be drawn last to appear on top in the gui
		int[] notes = {
				60, 62, 64, 65, 67, 69, 71, 61, 63, 66, 68, 70
		};

		for (int i = 0; i < keys.length; i++) {
			setupKey(keys[i], notes[i]);
		}

	}

	public void setupKey(Rectangle key, int note) {
		key.setOnMousePressed(event -> {
			channel.noteOn(note, 100);
		});
		key.setOnMouseReleased(event -> {
			channel.noteOff(note);
		});
	}

	// public void close() {
	// 	if (synthesizer != null) {
	// 		synthesizer.close();
	// 	}
	// }

}
