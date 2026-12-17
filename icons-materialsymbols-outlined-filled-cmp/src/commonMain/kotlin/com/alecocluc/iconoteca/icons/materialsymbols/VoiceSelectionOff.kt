package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.VoiceSelectionOff: ImageVector
    get() {
        if (_VoiceSelectionOff != null) {
            return _VoiceSelectionOff!!
        }
        _VoiceSelectionOff = ImageVector.Builder(
            name = "VoiceSelectionOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(841f, 755f)
                lineTo(794f, 708f)
                quadTo(822f, 621f, 801f, 534f)
                quadTo(780f, 447f, 715f, 382f)
                lineTo(758f, 339f)
                quadTo(810f, 391f, 840f, 460.5f)
                quadTo(870f, 530f, 870f, 610f)
                quadTo(870f, 649f, 862.5f, 685f)
                quadTo(855f, 721f, 841f, 755f)
                close()
                moveTo(516f, 430f)
                lineTo(429f, 343f)
                lineTo(317f, 127f)
                lineTo(372f, 100f)
                lineTo(515f, 378f)
                quadTo(522f, 392f, 521.5f, 405f)
                quadTo(521f, 418f, 516f, 430f)
                close()
                moveTo(80f, 881f)
                lineTo(80f, 821f)
                quadTo(130f, 821f, 178.5f, 812f)
                quadTo(227f, 803f, 274f, 786f)
                quadTo(225f, 762f, 192.5f, 720f)
                quadTo(160f, 678f, 160f, 624f)
                lineTo(160f, 535f)
                lineTo(320f, 535f)
                lineTo(320f, 405f)
                lineTo(405f, 405f)
                lineTo(465f, 465f)
                lineTo(380f, 465f)
                lineTo(380f, 525f)
                quadTo(380f, 554f, 359.5f, 574.5f)
                quadTo(339f, 595f, 310f, 595f)
                lineTo(220f, 595f)
                lineTo(220f, 624f)
                quadTo(220f, 662f, 243.5f, 691.5f)
                quadTo(267f, 721f, 304f, 731f)
                lineTo(316f, 734f)
                quadTo(349f, 742f, 353f, 775f)
                quadTo(357f, 808f, 327f, 825f)
                quadTo(270f, 857f, 207.5f, 869f)
                quadTo(145f, 881f, 80f, 881f)
                close()
                moveTo(833f, 919f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                close()
            }
        }.build()
        return _VoiceSelectionOff!!
    }

@Suppress("ObjectPropertyName")
private var _VoiceSelectionOff: ImageVector? = null
