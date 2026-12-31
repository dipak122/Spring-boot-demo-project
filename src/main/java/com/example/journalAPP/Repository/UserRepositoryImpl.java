package com.example.journalAPP.Repository;

import com.example.journalAPP.Entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;


import java.util.List;

public class UserRepositoryImpl {
    @Autowired
    private MongoTemplate mongoTemplate;


   public List<User> getUserForSA(){
       Query query=new Query();
//       Criteria criteria=new Criteria();
//       query.addCriteria(criteria.orOperator(
//               Criteria.where("field").is("value"),
//               Criteria.where("field2").is("value2")
//       ));
       query.addCriteria(Criteria.where("email").exists(true));
//       query.addCriteria(Criteria.where("email").ne(null).ne(""));
       query.addCriteria(Criteria.where("sentimentAnalysis").is(true));
        List<User> users=mongoTemplate.find(query,User.class);
       return users;
   }
}
