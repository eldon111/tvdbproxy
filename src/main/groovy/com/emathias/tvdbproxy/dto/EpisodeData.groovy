package com.emathias.tvdbproxy.dto

import javax.xml.bind.annotation.XmlAccessType
import javax.xml.bind.annotation.XmlAccessorType
import javax.xml.bind.annotation.XmlElement
import javax.xml.bind.annotation.XmlRootElement

@XmlRootElement(name = "Data")
@XmlAccessorType(XmlAccessType.NONE)
class EpisodeData {

    @XmlElement(name = "Episode")
    List<Episode> episodes;
}
