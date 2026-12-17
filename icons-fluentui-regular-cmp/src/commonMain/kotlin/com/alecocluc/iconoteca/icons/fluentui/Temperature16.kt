package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Temperature16: ImageVector
    get() {
        if (_Temperature16 != null) {
            return _Temperature16!!
        }
        _Temperature16 = ImageVector.Builder(
            name = "Temperature16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 3.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                verticalLineToRelative(5.45f)
                arcToRelative(3.49f, 3.49f, 0f, false, true, -2.5f, 5.95f)
                arcTo(3.5f, 3.5f, 0f, false, true, 5f, 8.95f)
                verticalLineTo(3.5f)
                close()
                moveTo(7.5f, 2f)
                curveTo(6.67f, 2f, 6f, 2.67f, 6f, 3.5f)
                verticalLineToRelative(5.89f)
                lineToRelative(-0.17f, 0.15f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 13.9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 1.67f, -4.36f)
                lineTo(9f, 9.39f)
                verticalLineTo(3.5f)
                curveTo(9f, 2.67f, 8.33f, 2f, 7.5f, 2f)
                close()
                moveTo(8f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(4.09f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 1f, 0f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _Temperature16!!
    }

@Suppress("ObjectPropertyName")
private var _Temperature16: ImageVector? = null
