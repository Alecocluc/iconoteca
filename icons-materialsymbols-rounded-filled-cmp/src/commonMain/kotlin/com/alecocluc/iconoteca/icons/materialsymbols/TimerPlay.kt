package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TimerPlay: ImageVector
    get() {
        if (_TimerPlay != null) {
            return _TimerPlay!!
        }
        _TimerPlay = ImageVector.Builder(
            name = "TimerPlay",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(442f, 643f)
                lineTo(600f, 537f)
                quadTo(610f, 530f, 610f, 518f)
                quadTo(610f, 506f, 600f, 499f)
                lineTo(442f, 393f)
                quadTo(431f, 385f, 419f, 391.5f)
                quadTo(407f, 398f, 407f, 412f)
                lineTo(407f, 625f)
                quadTo(407f, 639f, 419f, 645f)
                quadTo(431f, 651f, 442f, 643f)
                close()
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
                moveTo(340.5f, 850.5f)
                quadTo(275f, 822f, 226f, 773f)
                quadTo(177f, 724f, 148.5f, 658.5f)
                quadTo(120f, 593f, 120f, 519f)
                quadTo(120f, 445f, 148.5f, 379.5f)
                quadTo(177f, 314f, 226f, 265f)
                quadTo(275f, 216f, 340.5f, 187.5f)
                quadTo(406f, 159f, 480f, 159f)
                quadTo(547f, 159f, 605.5f, 181f)
                quadTo(664f, 203f, 710f, 243f)
                lineTo(740f, 213f)
                quadTo(749f, 204f, 761.5f, 204f)
                quadTo(774f, 204f, 783f, 213f)
                quadTo(792f, 222f, 792f, 234.5f)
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
            }
        }.build()
        return _TimerPlay!!
    }

@Suppress("ObjectPropertyName")
private var _TimerPlay: ImageVector? = null
