package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.TimeAuto: ImageVector
    get() {
        if (_TimeAuto != null) {
            return _TimeAuto!!
        }
        _TimeAuto = ImageVector.Builder(
            name = "TimeAuto",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(327f, 675f)
                lineTo(390f, 675f)
                lineTo(413f, 605f)
                lineTo(545f, 605f)
                lineTo(568f, 675f)
                lineTo(633f, 675f)
                lineTo(516f, 347f)
                lineTo(444f, 347f)
                lineTo(327f, 675f)
                close()
                moveTo(429f, 557f)
                lineTo(480f, 404f)
                lineTo(530f, 557f)
                lineTo(429f, 557f)
                close()
                moveTo(360f, 100f)
                lineTo(360f, 40f)
                lineTo(600f, 40f)
                lineTo(600f, 100f)
                lineTo(360f, 100f)
                close()
                moveTo(340.5f, 850.5f)
                quadTo(275f, 822f, 226f, 773f)
                quadTo(177f, 724f, 148.5f, 658.5f)
                quadTo(120f, 593f, 120f, 519f)
                quadTo(120f, 445f, 148.5f, 379.5f)
                quadTo(177f, 314f, 226f, 265f)
                quadTo(275f, 216f, 340.5f, 187.5f)
                quadTo(406f, 159f, 480f, 159f)
                quadTo(547f, 159f, 606f, 181.5f)
                quadTo(665f, 204f, 711f, 244f)
                lineTo(762f, 193f)
                lineTo(804f, 235f)
                lineTo(753f, 286f)
                quadTo(789f, 326f, 814.5f, 383f)
                quadTo(840f, 440f, 840f, 519f)
                quadTo(840f, 593f, 811.5f, 658.5f)
                quadTo(783f, 724f, 734f, 773f)
                quadTo(685f, 822f, 619.5f, 850.5f)
                quadTo(554f, 879f, 480f, 879f)
                quadTo(406f, 879f, 340.5f, 850.5f)
                close()
                moveTo(692.5f, 731.5f)
                quadTo(780f, 644f, 780f, 519f)
                quadTo(780f, 394f, 692.5f, 306.5f)
                quadTo(605f, 219f, 480f, 219f)
                quadTo(355f, 219f, 267.5f, 306.5f)
                quadTo(180f, 394f, 180f, 519f)
                quadTo(180f, 644f, 267.5f, 731.5f)
                quadTo(355f, 819f, 480f, 819f)
                quadTo(605f, 819f, 692.5f, 731.5f)
                close()
                moveTo(480f, 520f)
                close()
            }
        }.build()
        return _TimeAuto!!
    }

@Suppress("ObjectPropertyName")
private var _TimeAuto: ImageVector? = null
