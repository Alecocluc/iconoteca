package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Tooltip2: ImageVector
    get() {
        if (_Tooltip2 != null) {
            return _Tooltip2!!
        }
        _Tooltip2 = ImageVector.Builder(
            name = "Tooltip2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 561f)
                lineTo(553f, 561f)
                lineTo(553f, 501f)
                lineTo(240f, 501f)
                lineTo(240f, 561f)
                close()
                moveTo(240f, 431f)
                lineTo(720f, 431f)
                lineTo(720f, 371f)
                lineTo(240f, 371f)
                lineTo(240f, 431f)
                close()
                moveTo(240f, 301f)
                lineTo(720f, 301f)
                lineTo(720f, 241f)
                lineTo(240f, 241f)
                lineTo(240f, 301f)
                close()
                moveTo(140f, 723f)
                quadTo(115.25f, 723f, 97.63f, 705.37f)
                quadTo(80f, 687.75f, 80f, 663f)
                lineTo(80f, 140f)
                quadTo(80f, 115.25f, 97.63f, 97.62f)
                quadTo(115.25f, 80f, 140f, 80f)
                lineTo(820f, 80f)
                quadTo(844.75f, 80f, 862.38f, 97.62f)
                quadTo(880f, 115.25f, 880f, 140f)
                lineTo(880f, 663f)
                quadTo(880f, 687.75f, 862.38f, 705.37f)
                quadTo(844.75f, 723f, 820f, 723f)
                lineTo(584f, 723f)
                lineTo(505f, 842f)
                quadTo(500f, 849f, 494f, 852.5f)
                quadTo(488f, 856f, 480f, 856f)
                quadTo(472f, 856f, 466f, 852.5f)
                quadTo(460f, 849f, 455f, 842f)
                lineTo(376f, 723f)
                lineTo(140f, 723f)
                close()
                moveTo(480f, 772f)
                lineTo(552f, 663f)
                lineTo(820f, 663f)
                lineTo(820f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 663f)
                lineTo(408f, 663f)
                lineTo(480f, 772f)
                close()
                moveTo(480f, 401f)
                close()
            }
        }.build()
        return _Tooltip2!!
    }

@Suppress("ObjectPropertyName")
private var _Tooltip2: ImageVector? = null
