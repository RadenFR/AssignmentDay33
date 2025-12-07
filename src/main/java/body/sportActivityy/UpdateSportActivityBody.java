package body.sportActivityy;

import org.json.JSONObject;
import org.json.JSONTokener;
import utilss.Utils;

import java.io.FileInputStream;

public class UpdateSportActivityBody {

    public JSONObject getBodyFromFile(String filePath, String dateAfterFourDays) throws Exception {
        FileInputStream file = new FileInputStream(filePath);
        JSONObject body = new JSONObject(new JSONTokener(file));
        body.put("activity_date", Utils.getDateAfterFourDays());
        file.close();
        return body;
    }
}