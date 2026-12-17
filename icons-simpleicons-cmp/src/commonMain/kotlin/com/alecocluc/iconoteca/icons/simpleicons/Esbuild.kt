package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Esbuild: ImageVector
    get() {
        if (_Esbuild != null) {
            return _Esbuild!!
        }
        _Esbuild = ImageVector.Builder(
            name = "Esbuild",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                arcTo(12f, 12f, 0f, false, false, 0f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 12f, 0f)
                close()
                moveTo(6.718f, 5.282f)
                lineTo(13.436f, 12f)
                lineToRelative(-6.718f, 6.718f)
                lineToRelative(-2.036f, -2.036f)
                lineTo(9.364f, 12f)
                lineTo(4.682f, 7.318f)
                close()
                moveToRelative(7.2f, 0f)
                lineTo(20.636f, 12f)
                lineToRelative(-6.718f, 6.718f)
                lineToRelative(-2.036f, -2.036f)
                lineTo(16.564f, 12f)
                lineToRelative(-4.682f, -4.682f)
                close()
            }
        }.build()
        return _Esbuild!!
    }

@Suppress("ObjectPropertyName")
private var _Esbuild: ImageVector? = null
