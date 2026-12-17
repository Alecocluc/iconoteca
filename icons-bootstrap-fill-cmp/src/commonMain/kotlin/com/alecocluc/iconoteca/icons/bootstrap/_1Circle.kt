package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Fill._1Circle: ImageVector
    get() {
        if (__1Circle != null) {
            return __1Circle!!
        }
        __1Circle = ImageVector.Builder(
            name = "_1Circle",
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
                moveTo(9.283f, 4.002f)
                horizontalLineTo(7.971f)
                lineTo(6.072f, 5.385f)
                verticalLineToRelative(1.271f)
                lineToRelative(1.834f, -1.318f)
                horizontalLineToRelative(0.065f)
                verticalLineTo(12f)
                horizontalLineToRelative(1.312f)
                close()
            }
        }.build()
        return __1Circle!!
    }

@Suppress("ObjectPropertyName")
private var __1Circle: ImageVector? = null
