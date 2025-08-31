package chenjunfu2.caa.carpet;

import carpet.CarpetExtension;
import carpet.CarpetServer;
import chenjunfu2.caa.CAA;
import chenjunfu2.caa.translations.ModTranslations;

import java.util.Map;

public class CarpetAbsAddition implements CarpetExtension
{
	//private static final SettingsManager CAASettingsManager = new SettingsManager(CAA.version, CAA.MOD_ID, CAA.MOD_NAME);//注册自定义命令使用
	private static final CarpetAbsAddition INSTANCE = new CarpetAbsAddition();
	
	public static void init()//用于初始化静态成员与carpet
	{
		CarpetServer.manageExtension(INSTANCE);
		//SettingsManager.registerGlobalRuleObserver(INSTANCE::ruleChanged);//注册规则修改监视器
	}
	
	/*
	public void ruleChanged(ServerCommandSource source, CarpetRule<?> changedRule, String userInput)//规则修改回调
	{
		if (!changedRule.categories().contains(CAA.MOD_ID))//如果当前规则集不属于本mod则忽略
		{
			return;
		}
		
		//CAA.LOGGER.info("CarpetSettings ruleChanged call");
	}
	*/
	
	@Override
	public Map<String, String> canHasTranslations(String lang)//注册语言
	{
		return ModTranslations.updateTranslations("assets/caa/lang/%s.json".formatted(lang));//gradlew插件会把yml转换到json
	}
	
	@Override
	public void onGameStarted()//注册规则
	{
		//CAASettingsManager.parseSettingsClass(CarpetAbsAdditionSettings.class);//注册自定义命令（前缀为自定义）
		CarpetServer.settingsManager.parseSettingsClass(CarpetAbsAdditionSettings.class);//与/carpet注册到一起（前缀为carpet）
	}
	
	//@Override
	//public SettingsManager extensionSettingsManager()//注册自定义前缀命令
	//{
	//	return CAASettingsManager;
	//}
	
	@Override
	public String version()//注册版本
	{
		return CAA.version;
	}
	
	//在此覆写父类方法以处理其它carpet事件
}
