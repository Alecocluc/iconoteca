package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Fill._7Square: ImageVector
    get() {
        if (__7Square != null) {
            return __7Square!!
        }
        __7Square = ImageVector.Builder(
            name = "_7Square",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
                moveToRelative(3.37f, 5.11f)
                verticalLineTo(4.001f)
                horizontalLineToRelative(5.308f)
                verticalLineTo(5.15f)
                lineTo(7.42f, 12f)
                horizontalLineTo(6.025f)
                lineToRelative(3.317f, -6.82f)
                verticalLineToRelative(-0.07f)
                horizontalLineTo(5.369f)
                close()
            }
        }.build()
        return __7Square!!
    }

@Suppress("ObjectPropertyName")
private var __7Square: ImageVector? = null
