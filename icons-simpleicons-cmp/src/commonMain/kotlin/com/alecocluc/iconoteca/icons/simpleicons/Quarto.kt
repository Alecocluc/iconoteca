package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Quarto: ImageVector
    get() {
        if (_Quarto != null) {
            return _Quarto!!
        }
        _Quarto = ImageVector.Builder(
            name = "Quarto",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.65f, 12.854f)
                verticalLineTo(24f)
                curveToRelative(6.042f, -0.325f, 10.923f, -5.105f, 11.33f, -11.125f)
                horizontalLineTo(12.65f)
                close()
                moveToRelative(-1.504f, 0f)
                horizontalLineTo(0.02f)
                curveToRelative(0.427f, 5.94f, 5.166f, 10.699f, 11.105f, 11.105f)
                verticalLineTo(12.854f)
                close()
                moveToRelative(1.505f, -1.505f)
                horizontalLineTo(24f)
                curveTo(23.675f, 5.247f, 18.753f, 0.325f, 12.65f, 0f)
                close()
                moveToRelative(-1.505f, 0f)
                verticalLineTo(0f)
                curveTo(5.106f, 0.427f, 0.326f, 5.308f, 0f, 11.35f)
                close()
            }
        }.build()
        return _Quarto!!
    }

@Suppress("ObjectPropertyName")
private var _Quarto: ImageVector? = null
