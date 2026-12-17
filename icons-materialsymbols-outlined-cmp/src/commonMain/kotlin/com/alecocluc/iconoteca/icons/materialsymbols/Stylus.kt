package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Stylus: ImageVector
    get() {
        if (_Stylus != null) {
            return _Stylus!!
        }
        _Stylus = ImageVector.Builder(
            name = "Stylus",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(167f, 840f)
                quadTo(146f, 845f, 130.5f, 829.5f)
                quadTo(115f, 814f, 120f, 793f)
                lineTo(160f, 602f)
                lineTo(358f, 800f)
                lineTo(167f, 840f)
                close()
                moveTo(358f, 800f)
                lineTo(160f, 602f)
                lineTo(633f, 129f)
                quadTo(650f, 112f, 675f, 112f)
                quadTo(700f, 112f, 717f, 129f)
                lineTo(831f, 243f)
                quadTo(848f, 260f, 848f, 285f)
                quadTo(848f, 310f, 831f, 327f)
                lineTo(358f, 800f)
                close()
                moveTo(675f, 172f)
                lineTo(233f, 614f)
                lineTo(346f, 727f)
                lineTo(788f, 285f)
                lineTo(675f, 172f)
                close()
            }
        }.build()
        return _Stylus!!
    }

@Suppress("ObjectPropertyName")
private var _Stylus: ImageVector? = null
