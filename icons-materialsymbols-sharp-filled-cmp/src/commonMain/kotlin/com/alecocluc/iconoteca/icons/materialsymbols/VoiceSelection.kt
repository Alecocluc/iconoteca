package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.VoiceSelection: ImageVector
    get() {
        if (_VoiceSelection != null) {
            return _VoiceSelection!!
        }
        _VoiceSelection = ImageVector.Builder(
            name = "VoiceSelection",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(644f, 767f)
                lineTo(602f, 725f)
                quadTo(625f, 702f, 637.5f, 673f)
                quadTo(650f, 644f, 650f, 610f)
                quadTo(650f, 576f, 637.5f, 547f)
                quadTo(625f, 518f, 602f, 495f)
                lineTo(644f, 453f)
                quadTo(674f, 483f, 692f, 523.5f)
                quadTo(710f, 564f, 710f, 610f)
                quadTo(710f, 656f, 692f, 696.5f)
                quadTo(674f, 737f, 644f, 767f)
                close()
                moveTo(758f, 881f)
                lineTo(715f, 838f)
                quadTo(759f, 794f, 784.5f, 735.5f)
                quadTo(810f, 677f, 810f, 610f)
                quadTo(810f, 543f, 784.5f, 484.5f)
                quadTo(759f, 426f, 715f, 382f)
                lineTo(758f, 339f)
                quadTo(810f, 391f, 840f, 460.5f)
                quadTo(870f, 530f, 870f, 610f)
                quadTo(870f, 690f, 840f, 759.5f)
                quadTo(810f, 829f, 758f, 881f)
                close()
                moveTo(80f, 881f)
                lineTo(80f, 821f)
                lineTo(274f, 821f)
                lineTo(274f, 786f)
                quadTo(225f, 762f, 192.5f, 720f)
                quadTo(160f, 678f, 160f, 624f)
                lineTo(160f, 535f)
                lineTo(320f, 535f)
                lineTo(320f, 405f)
                lineTo(437f, 405f)
                lineTo(317f, 127f)
                lineTo(372f, 102f)
                lineTo(515f, 435f)
                lineTo(515f, 465f)
                lineTo(380f, 465f)
                lineTo(380f, 595f)
                lineTo(220f, 595f)
                lineTo(220f, 624f)
                quadTo(220f, 662f, 243.5f, 691.5f)
                quadTo(267f, 721f, 304f, 731f)
                lineTo(327f, 734f)
                lineTo(327f, 881f)
                lineTo(80f, 881f)
                close()
            }
        }.build()
        return _VoiceSelection!!
    }

@Suppress("ObjectPropertyName")
private var _VoiceSelection: ImageVector? = null
