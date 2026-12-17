package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Timer: ImageVector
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
                quadTo(377.25f, 100f, 368.63f, 91.32f)
                quadTo(360f, 82.65f, 360f, 69.82f)
                quadTo(360f, 57f, 368.63f, 48.5f)
                quadTo(377.25f, 40f, 390f, 40f)
                lineTo(570f, 40f)
                quadTo(582.75f, 40f, 591.38f, 48.68f)
                quadTo(600f, 57.35f, 600f, 70.18f)
                quadTo(600f, 83f, 591.38f, 91.5f)
                quadTo(582.75f, 100f, 570f, 100f)
                lineTo(390f, 100f)
                close()
                moveTo(501.5f, 538.37f)
                quadTo(510f, 529.75f, 510f, 517f)
                lineTo(510f, 347f)
                quadTo(510f, 334.25f, 501.32f, 325.62f)
                quadTo(492.65f, 317f, 479.82f, 317f)
                quadTo(467f, 317f, 458.5f, 325.62f)
                quadTo(450f, 334.25f, 450f, 347f)
                lineTo(450f, 517f)
                quadTo(450f, 529.75f, 458.68f, 538.37f)
                quadTo(467.35f, 547f, 480.18f, 547f)
                quadTo(493f, 547f, 501.5f, 538.37f)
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
        return _Timer!!
    }

@Suppress("ObjectPropertyName")
private var _Timer: ImageVector? = null
