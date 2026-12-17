package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CircleOff32: ImageVector
    get() {
        if (_CircleOff32 != null) {
            return _CircleOff32!!
        }
        _CircleOff32 = ImageVector.Builder(
            name = "CircleOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.3f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(26f, 26f)
                arcToRelative(1f, 1f, 0f, true, true, -1.4f, 1.4f)
                lineToRelative(-3.13f, -3.12f)
                arcTo(14f, 14f, 0f, false, true, 5.42f, 6.83f)
                lineTo(2.29f, 3.71f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.42f)
                close()
                moveToRelative(4.54f, 5.95f)
                arcToRelative(12f, 12f, 0f, false, false, 16.9f, 16.9f)
                lineTo(6.85f, 8.26f)
                close()
                moveTo(16f, 2f)
                arcToRelative(14f, 14f, 0f, false, true, 11.5f, 21.97f)
                lineToRelative(-1.43f, -1.44f)
                arcToRelative(12f, 12f, 0f, false, false, -16.6f, -16.6f)
                lineTo(8.03f, 4.5f)
                arcTo(13.93f, 13.93f, 0f, false, true, 16f, 2f)
                close()
            }
        }.build()
        return _CircleOff32!!
    }

@Suppress("ObjectPropertyName")
private var _CircleOff32: ImageVector? = null
