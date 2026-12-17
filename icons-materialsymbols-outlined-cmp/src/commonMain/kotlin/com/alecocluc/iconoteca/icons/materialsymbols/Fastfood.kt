package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Fastfood: ImageVector
    get() {
        if (_Fastfood != null) {
            return _Fastfood!!
        }
        _Fastfood = ImageVector.Builder(
            name = "Fastfood",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(575f, 596f)
                quadTo(552f, 544f, 484.5f, 513.5f)
                quadTo(417f, 483f, 344f, 483f)
                quadTo(271f, 483f, 203.5f, 513.5f)
                quadTo(136f, 544f, 112f, 596f)
                lineTo(575f, 596f)
                close()
                moveTo(40f, 656f)
                quadTo(40f, 547f, 133f, 485f)
                quadTo(226f, 423f, 344f, 423f)
                quadTo(462f, 423f, 555f, 485f)
                quadTo(648f, 547f, 648f, 656f)
                lineTo(40f, 656f)
                close()
                moveTo(40f, 784f)
                lineTo(40f, 724f)
                lineTo(648f, 724f)
                lineTo(648f, 784f)
                lineTo(40f, 784f)
                close()
                moveTo(708f, 920f)
                lineTo(708f, 860f)
                lineTo(794f, 860f)
                lineTo(851f, 280f)
                lineTo(453f, 280f)
                lineTo(446f, 220f)
                lineTo(651f, 220f)
                lineTo(651f, 40f)
                lineTo(711f, 40f)
                lineTo(711f, 220f)
                lineTo(920f, 220f)
                lineTo(853f, 860f)
                quadTo(849.91f, 885.86f, 830.33f, 902.93f)
                quadTo(810.76f, 920f, 785f, 920f)
                lineTo(708f, 920f)
                close()
                moveTo(708f, 860f)
                lineTo(794f, 860f)
                lineTo(708f, 860f)
                close()
                moveTo(70f, 920f)
                quadTo(57.25f, 920f, 48.63f, 911.37f)
                quadTo(40f, 902.75f, 40f, 890f)
                lineTo(40f, 860f)
                lineTo(648f, 860f)
                lineTo(648f, 890.18f)
                quadTo(648f, 903f, 639.38f, 911.5f)
                quadTo(630.75f, 920f, 618f, 920f)
                lineTo(70f, 920f)
                close()
                moveTo(344f, 596f)
                close()
            }
        }.build()
        return _Fastfood!!
    }

@Suppress("ObjectPropertyName")
private var _Fastfood: ImageVector? = null
