package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DataLine16: ImageVector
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
                moveTo(13f, 6f)
                arcToRelative(2f, 2f, 0f, true, false, -1.5f, -0.67f)
                lineTo(9.97f, 7.25f)
                arcToRelative(2f, 2f, 0f, false, false, -2.8f, 2.56f)
                lineToRelative(-2.5f, 1.08f)
                arcToRelative(2f, 2f, 0f, true, false, 0.32f, 0.94f)
                lineToRelative(2.84f, -1.21f)
                arcToRelative(2f, 2f, 0f, false, false, 2.87f, -2.68f)
                lineToRelative(1.63f, -2.05f)
                arcTo(2f, 2f, 0f, false, false, 13f, 6f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
                moveToRelative(-9f, 7f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(6f, -3f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
            }
        }.build()
        return _DataLine16!!
    }

@Suppress("ObjectPropertyName")
private var _DataLine16: ImageVector? = null
