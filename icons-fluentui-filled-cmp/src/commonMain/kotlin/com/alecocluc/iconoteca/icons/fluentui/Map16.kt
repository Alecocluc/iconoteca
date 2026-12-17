package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Map16: ImageVector
    get() {
        if (_Map16 != null) {
            return _Map16!!
        }
        _Map16 = ImageVector.Builder(
            name = "Map16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 2.22f)
                lineTo(1.24f, 4.58f)
                arcTo(0.5f, 0.5f, 0f, false, false, 1f, 5f)
                verticalLineToRelative(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.76f, 0.42f)
                lineTo(5f, 11.9f)
                verticalLineTo(2.22f)
                close()
                moveToRelative(1f, 9.59f)
                lineToRelative(4f, 2f)
                verticalLineTo(4.19f)
                lineToRelative(-4f, -2f)
                verticalLineToRelative(9.62f)
                close()
                moveToRelative(8.77f, -0.39f)
                lineTo(11f, 13.78f)
                verticalLineTo(4.1f)
                lineToRelative(3.23f, -2.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.77f, 0.42f)
                verticalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.23f, 0.42f)
                close()
            }
        }.build()
        return _Map16!!
    }

@Suppress("ObjectPropertyName")
private var _Map16: ImageVector? = null
