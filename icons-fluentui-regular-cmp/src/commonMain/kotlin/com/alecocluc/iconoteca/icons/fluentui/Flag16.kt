package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Flag16: ImageVector
    get() {
        if (_Flag16 != null) {
            return _Flag16!!
        }
        _Flag16 = ImageVector.Builder(
            name = "Flag16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 9f)
                verticalLineTo(3f)
                horizontalLineToRelative(8.03f)
                lineToRelative(-1.94f, 2.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.6f)
                lineTo(12.03f, 9f)
                horizontalLineTo(4f)
                close()
                moveToRelative(0f, 1f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.4f, -0.8f)
                lineTo(11.12f, 6f)
                lineToRelative(2.3f, -3.2f)
                arcTo(0.5f, 0.5f, 0f, false, false, 13f, 2f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(10f)
                close()
            }
        }.build()
        return _Flag16!!
    }

@Suppress("ObjectPropertyName")
private var _Flag16: ImageVector? = null
