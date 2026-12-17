package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.VoiceSelectionOff: ImageVector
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
                moveTo(429f, 343f)
                lineTo(317f, 127f)
                lineTo(372f, 100f)
                lineTo(516f, 381f)
                lineTo(516f, 430f)
                lineTo(429f, 343f)
                close()
                moveTo(833f, 919f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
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
                lineTo(405f, 405f)
                lineTo(465f, 465f)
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
        return _VoiceSelectionOff!!
    }

@Suppress("ObjectPropertyName")
private var _VoiceSelectionOff: ImageVector? = null
