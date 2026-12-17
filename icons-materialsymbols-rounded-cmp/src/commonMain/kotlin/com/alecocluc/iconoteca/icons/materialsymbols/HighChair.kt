package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.HighChair: ImageVector
    get() {
        if (_HighChair != null) {
            return _HighChair!!
        }
        _HighChair = ImageVector.Builder(
            name = "HighChair",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(273f, 840f)
                quadTo(259f, 840f, 250f, 830.5f)
                quadTo(241f, 821f, 243f, 807f)
                lineTo(281f, 399f)
                lineTo(247f, 203f)
                quadTo(243f, 179f, 259.5f, 149.5f)
                quadTo(276f, 120f, 330f, 120f)
                quadTo(387f, 120f, 431f, 155.5f)
                quadTo(475f, 191f, 485f, 248f)
                lineTo(505f, 367f)
                lineTo(690f, 367f)
                quadTo(703f, 367f, 711.5f, 375.5f)
                quadTo(720f, 384f, 720f, 397f)
                quadTo(720f, 410f, 711.5f, 418.5f)
                quadTo(703f, 427f, 690f, 427f)
                lineTo(639f, 427f)
                lineTo(674f, 807f)
                quadTo(676f, 820f, 667f, 830f)
                quadTo(658f, 840f, 644f, 840f)
                quadTo(633f, 840f, 624f, 832f)
                quadTo(615f, 824f, 614f, 813f)
                lineTo(609f, 757f)
                lineTo(308f, 757f)
                lineTo(302f, 813f)
                quadTo(301f, 824f, 292.5f, 832f)
                quadTo(284f, 840f, 273f, 840f)
                close()
                moveTo(330f, 367f)
                lineTo(444f, 367f)
                lineTo(425f, 258f)
                quadTo(419f, 223f, 392f, 201.5f)
                quadTo(365f, 180f, 330f, 180f)
                lineTo(304f, 180f)
                lineTo(330f, 367f)
                close()
                moveTo(330f, 367f)
                lineTo(444f, 367f)
                lineTo(330f, 367f)
                close()
                moveTo(313f, 697f)
                lineTo(604f, 697f)
                lineTo(594f, 592f)
                lineTo(323f, 592f)
                lineTo(313f, 697f)
                close()
                moveTo(328f, 532f)
                lineTo(588f, 532f)
                lineTo(579f, 427f)
                lineTo(338f, 427f)
                lineTo(328f, 532f)
                close()
            }
        }.build()
        return _HighChair!!
    }

@Suppress("ObjectPropertyName")
private var _HighChair: ImageVector? = null
