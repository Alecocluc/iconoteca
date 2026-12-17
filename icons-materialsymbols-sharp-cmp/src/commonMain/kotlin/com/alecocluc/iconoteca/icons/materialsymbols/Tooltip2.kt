package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Tooltip2: ImageVector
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
                moveTo(480f, 880f)
                lineTo(376f, 723f)
                lineTo(80f, 723f)
                lineTo(80f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 723f)
                lineTo(584f, 723f)
                lineTo(480f, 880f)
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
