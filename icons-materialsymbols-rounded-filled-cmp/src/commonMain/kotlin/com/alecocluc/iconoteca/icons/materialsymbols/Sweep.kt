package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Sweep: ImageVector
    get() {
        if (_Sweep != null) {
            return _Sweep!!
        }
        _Sweep = ImageVector.Builder(
            name = "Sweep",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(441f, 720f)
                quadTo(428.25f, 720f, 419.63f, 711.32f)
                quadTo(411f, 702.65f, 411f, 689.82f)
                quadTo(411f, 677f, 419.63f, 668.5f)
                quadTo(428.25f, 660f, 441f, 660f)
                lineTo(603f, 660f)
                quadTo(615.75f, 660f, 624.38f, 668.68f)
                quadTo(633f, 677.35f, 633f, 690.18f)
                quadTo(633f, 703f, 624.38f, 711.5f)
                quadTo(615.75f, 720f, 603f, 720f)
                lineTo(441f, 720f)
                close()
                moveTo(241f, 635f)
                lineTo(615f, 261f)
                quadTo(624f, 252f, 636f, 252.5f)
                quadTo(648f, 253f, 657f, 261.84f)
                quadTo(666f, 270.68f, 666f, 282.84f)
                quadTo(666f, 295f, 657f, 304f)
                lineTo(262f, 699f)
                quadTo(253f, 708f, 241f, 708f)
                quadTo(229f, 708f, 220f, 699f)
                lineTo(36f, 515f)
                quadTo(27f, 506.2f, 27.5f, 494.1f)
                quadTo(28f, 482f, 36.84f, 473f)
                quadTo(45.68f, 464f, 57.84f, 464f)
                quadTo(70f, 464f, 79f, 473f)
                lineTo(241f, 635f)
                close()
                moveTo(603f, 545f)
                quadTo(590.25f, 545f, 581.63f, 536.32f)
                quadTo(573f, 527.65f, 573f, 514.82f)
                quadTo(573f, 502f, 581.63f, 493.5f)
                quadTo(590.25f, 485f, 603f, 485f)
                lineTo(768f, 485f)
                quadTo(780.75f, 485f, 789.38f, 493.68f)
                quadTo(798f, 502.35f, 798f, 515.18f)
                quadTo(798f, 528f, 789.38f, 536.5f)
                quadTo(780.75f, 545f, 768f, 545f)
                lineTo(603f, 545f)
                close()
                moveTo(768f, 370f)
                quadTo(755.25f, 370f, 746.63f, 361.32f)
                quadTo(738f, 352.65f, 738f, 339.82f)
                quadTo(738f, 327f, 746.63f, 318.5f)
                quadTo(755.25f, 310f, 768f, 310f)
                lineTo(930f, 310f)
                quadTo(942.75f, 310f, 951.38f, 318.68f)
                quadTo(960f, 327.35f, 960f, 340.18f)
                quadTo(960f, 353f, 951.38f, 361.5f)
                quadTo(942.75f, 370f, 930f, 370f)
                lineTo(768f, 370f)
                close()
            }
        }.build()
        return _Sweep!!
    }

@Suppress("ObjectPropertyName")
private var _Sweep: ImageVector? = null
