package _TIcket_Booking.services;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import _TIcket_Booking.entities.Train;

public class TrainService {
    private List<Train> trainList;

    private  ObjectMapper objectMapper = new  ObjectMapper();
	private static final String TRAINS_PATH = "../localDb/trains.json";

	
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

}
