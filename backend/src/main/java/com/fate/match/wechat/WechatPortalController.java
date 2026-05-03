package com.fate.match.wechat;

import me.chanjar.weixin.mp.api.WxMpService;
import me.chanjar.weixin.mp.bean.message.WxMpXmlMessage;
import me.chanjar.weixin.mp.bean.message.WxMpXmlOutMessage;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/wechat/portal")
public class WechatPortalController {
    private final WxMpService wxMpService;

    public WechatPortalController(WxMpService wxMpService) {
        this.wxMpService = wxMpService;
    }

    @GetMapping
    public ResponseEntity<String> verify(@RequestParam String signature,
                                         @RequestParam String timestamp,
                                         @RequestParam String nonce,
                                         @RequestParam String echostr) {
        if (!wxMpService.checkSignature(timestamp, nonce, signature)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("invalid signature");
        }
        return ResponseEntity.ok(echostr);
    }

    @PostMapping(produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> receive(@RequestParam String signature,
                                          @RequestParam String timestamp,
                                          @RequestParam String nonce,
                                          @RequestBody String body) {
        if (!wxMpService.checkSignature(timestamp, nonce, signature)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("invalid signature");
        }

        WxMpXmlMessage message = WxMpXmlMessage.fromXml(body);
        String reply = replyText(message);
        WxMpXmlOutMessage out = WxMpXmlOutMessage.TEXT()
                .fromUser(message.getToUser())
                .toUser(message.getFromUser())
                .content(reply)
                .build();
        return ResponseEntity.ok(out.toXml());
    }

    private String replyText(WxMpXmlMessage message) {
        if ("event".equals(message.getMsgType()) && "subscribe".equalsIgnoreCase(message.getEvent())) {
            return "欢迎关注千里姻缘，请点击公众号文章链接进入相亲资料页面。";
        }
        if ("text".equals(message.getMsgType())) {
            return "已收到你的消息：" + message.getContent() + "\n请点击公众号文章链接进入相亲资料页面。";
        }
        return "已收到你的消息，请点击公众号文章链接进入相亲资料页面。";
    }
}
