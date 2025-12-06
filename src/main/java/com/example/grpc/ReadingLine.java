//$Id$
package com.example.grpc;
import java.io.*;
import java.util.Arrays;

public class ReadingLine {
	
	public static void main(String args[])throws Exception {
		File file=new File("/Users/mohan-23529/Desktop/v3_Merged.txt");
		file.createNewFile();
		String str="copytask:zohomonitoringjs,copytask:zohomonitoringcss,copytask:zohocomponentsjs,copytask:zohocomponentsv4js,copytask:zohowmsapilib,copytask:zohowmsapixml,copytask:zohowmsapiblog,copytask:zohoacsapiblog,replacefile:acsprop,copytask:zohoacsapi,copytask:zohoacsapijs,copytask:zohoacsapijar,replacedir:acscontextstruts,replacedir:acscontextsecurity,replacedir:acscontextjs,copytask:zohocomponentscss,copytask:zohocomponentsv4css,copytask:tpjs,copytask:tpjs1,copytask:tpjs2,copytask:tpdashjs,copytask:tplicimg,copytask:tplang,copytask:tpdhtml,copytask:tpcss,copytask:tpstyle,copytask:tpjars,copytask:zohoaccountsjar,copytask:zohoaccounts,copytask:zohosecurityjar,copytask:zohosecurityjacksonjar,copytask:zohosecurityconf,copytask:zohosecurityxsd,copytask:zohosecurityregex,copytask:zodagentjar,copytask:zodagentconf,copytask:storehandler,copytask:ear,copytask:earlib,copytask:earconfig,copytask:zohologs,copytask:zohologsblog,unzip:zezohoeditor,unzip:zewar,copytask:zohoeditor,copytask:zewarfiles,copytask:dfs,copytask:license,copytask:tpsrclic,copytask:saslite,copytask:mqueue,copytask:blog,copyfiletask:qntrl_version,copytask:prdpkg,copytask:prdpkgzip,copytask:context,chmod:shfile,copyfiletask:preprodpersconf,copytask:webapps,copytask:i18ntxt,exec:clientjson,copytask:jsoncpy,del:jsondel,copytask:zcharts,copytask:zreports,exec:crtjs,copytask:crtjs,exec:crtdoc,copytask:crtdoc,exec:loggmerge,replacedir:changesecurityxsdloc,copytask:zfsclient,copytask:zapps,copytask:transmailapiclient,copytask:zfsngclientjar,copytask:zfsngclient,copytask:zappsclient,copytask:zappsclientconf,copytask:zpreviewengine,copytask:zohocraftgridjs,copytask:zohocraftgridcss,copytask:dxengine,copytask:ediscovery,copytask:emailtemplatejs,copytask:emailtemplatei18njs,copytask:emailtemplatecss,copytask:emailtemplateimages,copytask:emailtemplatehtml,copytask:zcql,copytask:zohopnsapiblog,copytask:zohopnslib,${circuit_copytasks},copytask:jakarta,copytask:zqueue,copytask:zohoflowjs,copytask:zohoflowcss,copytask:zsignalslib,copytask:zsignalsconf,copytask:zohoawsserverjar,copytask:zohoawsserverprop,copytask:dreclientjar,copytask:dreclientconf,copytask:hbase,copytask:hbase_jcl";
		String arr[]=str.split(",");
		System.out.println(Arrays.toString(arr));
		FileWriter write=new FileWriter(file);
		for(String task:arr) {
			write.write(task+System.lineSeparator());
		}
		write.close();
		System.out.println("File write process completed");
	}
}
