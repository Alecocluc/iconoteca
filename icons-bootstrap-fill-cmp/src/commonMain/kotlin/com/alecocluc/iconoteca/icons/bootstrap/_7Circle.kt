package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Fill._7Circle: ImageVector
    get() {
        if (__7Circle != null) {
            return __7Circle!!
        }
        __7Circle = ImageVector.Builder(
            name = "_7Circle",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 8f)
                arcTo(8f, 8f, 0f, true, true, 0f, 8f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                moveTo(5.37f, 5.11f)
                horizontalLineToRelative(3.972f)
                verticalLineToRelative(0.07f)
                lineTo(6.025f, 12f)
                horizontalLineTo(7.42f)
                lineToRelative(3.258f, -6.85f)
                verticalLineTo(4.002f)
                horizontalLineTo(5.369f)
                verticalLineToRelative(1.107f)
                close()
            }
        }.build()
        return __7Circle!!
    }

@Suppress("ObjectPropertyName")
private var __7Circle: ImageVector? = null
