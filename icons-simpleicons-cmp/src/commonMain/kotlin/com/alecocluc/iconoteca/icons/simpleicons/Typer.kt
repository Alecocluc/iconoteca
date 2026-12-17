package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Typer: ImageVector
    get() {
        if (_Typer != null) {
            return _Typer!!
        }
        _Typer = ImageVector.Builder(
            name = "Typer",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.818f, 3.646f)
                horizontalLineTo(2.182f)
                curveTo(0.982f, 3.646f, 0f, 4.483f, 0f, 5.505f)
                verticalLineToRelative(3.707f)
                horizontalLineToRelative(2.182f)
                verticalLineTo(5.486f)
                horizontalLineToRelative(19.636f)
                verticalLineToRelative(13.036f)
                horizontalLineTo(2.182f)
                verticalLineToRelative(-3.735f)
                horizontalLineTo(0f)
                verticalLineToRelative(3.726f)
                curveToRelative(0f, 1.022f, 0.982f, 1.84f, 2.182f, 1.84f)
                horizontalLineToRelative(19.636f)
                curveToRelative(1.2f, 0f, 2.182f, -0.818f, 2.182f, -1.84f)
                verticalLineTo(5.505f)
                curveToRelative(0f, -1.032f, -0.982f, -1.859f, -2.182f, -1.859f)
                close()
                moveToRelative(-10.909f, 12.07f)
                lineTo(15.273f, 12f)
                lineToRelative(-4.364f, -3.717f)
                verticalLineToRelative(2.787f)
                horizontalLineTo(0f)
                verticalLineToRelative(1.859f)
                horizontalLineToRelative(10.909f)
                verticalLineToRelative(2.787f)
                close()
            }
        }.build()
        return _Typer!!
    }

@Suppress("ObjectPropertyName")
private var _Typer: ImageVector? = null
