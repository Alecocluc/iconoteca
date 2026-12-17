package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Neovim: ImageVector
    get() {
        if (_Neovim != null) {
            return _Neovim!!
        }
        _Neovim = ImageVector.Builder(
            name = "Neovim",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.214f, 4.954f)
                verticalLineToRelative(13.615f)
                lineTo(7.655f, 24f)
                verticalLineTo(10.314f)
                lineTo(3.312f, 3.845f)
                lineTo(2.214f, 4.954f)
                close()
                moveToRelative(4.999f, 17.98f)
                lineToRelative(-4.557f, -4.548f)
                verticalLineTo(5.136f)
                lineToRelative(0.59f, -0.596f)
                lineToRelative(3.967f, 5.908f)
                verticalLineToRelative(12.485f)
                close()
                moveToRelative(14.573f, -4.457f)
                lineToRelative(-0.862f, 0.937f)
                lineToRelative(-4.24f, -6.376f)
                verticalLineTo(0f)
                lineToRelative(5.068f, 5.092f)
                lineToRelative(0.034f, 13.385f)
                close()
                moveTo(7.431f, 0.001f)
                lineToRelative(12.998f, 19.835f)
                lineToRelative(-3.637f, 3.637f)
                lineTo(3.787f, 3.683f)
                lineTo(7.43f, 0f)
                close()
            }
        }.build()
        return _Neovim!!
    }

@Suppress("ObjectPropertyName")
private var _Neovim: ImageVector? = null
