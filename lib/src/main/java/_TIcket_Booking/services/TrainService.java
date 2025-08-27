package _TIcket_Booking.services;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.ObjectMapper;


import _TIcket_Booking.entities.Train;


public class TrainService {
    
    private List<Train> trainList;

       private  ObjectMapper objectMapper = new  ObjectMapper();
	   private static final String TRAINS_PATH = "c:/Users/Giriraj/OneDrive/Desktop/TIcket_Booking/lib/src/main/java/_TIcket_Booking/localDb/trains.json";

    public TrainService() throws IOException {
        this.trainList = loadTrainsFromFile();
    }

    public List<Train> loadTrainsFromFile() throws IOException {
        File trainsFile = new File(TRAINS_PATH);
        return objectMapper.readValue(trainsFile, objectMapper.getTypeFactory().constructCollectionType(List.class, Train.class));
    }

 
	public void saveTrainListToFile(List<Train> trainList) throws IOException {
		File trainsFile = new File(TRAINS_PATH);
		objectMapper.writeValue(trainsFile,trainList);
	}

    public List<Train> searchtrains(String source , String destination){
         
		return trainList.stream().filter(train -> validTrain(train,source,destination)).collect(Collectors.toList());	
	}

    private boolean validTrain(Train train , String source, String destination){
        List<String> stationOrder= train.getStations();

        int sourceIndex= stationOrder.indexOf(source.toLowerCase());
        int destinationIndex = stationOrder.indexOf(destination.toLowerCase());

        return sourceIndex !=-1 && destinationIndex !=-1 && sourceIndex<destinationIndex;
    }

 //add the new train to the list of trains--
  public void addTrain(Train newTrain ) throws IOException{

    Optional<Train> existingTrain= trainList.stream().filter(train -> train.getTrainId().equalsIgnoreCase(newTrain.getTrainId())).findFirst();

    if(existingTrain.isPresent()){
        updateTrain(newTrain);
    }
    else{
        trainList.add(newTrain);
        saveTrainListToFile(trainList);
    }

  }

  //Update the existing Train--
  public void updateTrain(Train updatedTrain) throws IOException{

   // Find the index of the train with the same trainId
        OptionalInt index = IntStream.range(0, trainList.size())
                .filter(i -> trainList.get(i).getTrainId().equalsIgnoreCase(updatedTrain.getTrainId()))
                .findFirst();


         if (index.isPresent()) {
            // If found, replace the existing train with the updated one
            trainList.set(index.getAsInt(), updatedTrain);
            saveTrainListToFile(trainList);
        } else {
            // If not found, treat it as adding a new train
            addTrain(updatedTrain);
        }


  } 
   //Set the seats of the train after booking or cancelling a seat--
  public void setSeats(List<List<Integer>> seats){ 
    this.trainList.get(0).setSeats(seats);
    try{
        saveTrainListToFile(trainList);
    }
    catch(IOException e){
        System.out.println("There is something wrong!");
    }
}
}
