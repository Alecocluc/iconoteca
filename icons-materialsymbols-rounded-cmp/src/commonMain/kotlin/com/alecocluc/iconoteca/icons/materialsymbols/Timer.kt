package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Timer: ImageVector
    get() {
        if (_Timer != null) {
            return _Timer!!
        }
        _Timer = ImageVector.Builder(
            name = "Timer",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(390f, 100f)
                quadTo(377f, 100f, 368.5f, 91.5f)
                quadTo(360f, 83f, 360f, 70f)
                quadTo(360f, 57f, 368.5f, 48.5f)
                quadTo(377f, 40f, 390f, 40f)
                lineTo(570f, 40f)
                quadTo(583f, 40f, 591.5f, 48.5f)
                quadTo(600f, 57f, 600f, 70f)
                quadTo(600f, 83f, 591.5f, 91.5f)
                quadTo(583f, 100f, 570f, 100f)
                lineTo(390f, 100f)
                close()
                moveTo(501.5f, 538.5f)
                quadTo(510f, 530f, 510f, 517f)
                lineTo(510f, 347f)
                quadTo(510f, 334f, 501.5f, 325.5f)
                quadTo(493f, 317f, 480f, 317f)
                quadTo(467f, 317f, 458.5f, 325.5f)
                quadTo(450f, 334f, 450f, 347f)
                lineTo(450f, 517f)
                quadTo(450f, 530f, 458.5f, 538.5f)
                quadTo(467f, 547f, 480f, 547f)
                quadTo(493f, 547f, 501.5f, 538.5f)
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
                lineTo(741f, 214f)
                quadTo(750f, 205f, 762f, 205f)
                quadTo(774f, 205f, 783f, 214f)
                quadTo(792f, 223f, 792f, 235f)
                quadTo(792f, 247f, 783f, 256f)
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
        return _Timer!!
    }

@Suppress("ObjectPropertyName")
private var _Timer: ImageVector? = null
