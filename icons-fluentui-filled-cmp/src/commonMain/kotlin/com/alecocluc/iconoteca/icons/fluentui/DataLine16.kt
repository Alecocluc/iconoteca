package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataLine16: ImageVector
    get() {
        if (_DataLine16 != null) {
            return _DataLine16!!
        }
        _DataLine16 = ImageVector.Builder(
            name = "DataLine16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, -2.67f, 1.89f)
                lineTo(10.7f, 7.94f)
                arcToRelative(2f, 2f, 0f, false, true, -2.87f, 2.68f)
                lineTo(5f, 11.83f)
                lineToRelative(0.01f, 0.15f)
                verticalLineTo(12f)
                arcToRelative(2f, 2f, 0f, true, true, -0.34f, -1.11f)
                lineTo(7.17f, 9.8f)
                arcTo(2f, 2f, 0f, false, true, 9f, 7f)
                arcToRelative(2f, 2f, 0f, false, true, 0.97f, 0.25f)
                lineToRelative(1.53f, -1.92f)
                arcTo(2f, 2f, 0f, true, true, 15f, 4f)
                close()
            }
        }.build()
        return _DataLine16!!
    }

@Suppress("ObjectPropertyName")
private var _DataLine16: ImageVector? = null
