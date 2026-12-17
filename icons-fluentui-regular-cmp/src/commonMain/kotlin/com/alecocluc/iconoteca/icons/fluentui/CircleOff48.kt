package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CircleOff48: ImageVector
    get() {
        if (_CircleOff48 != null) {
            return _CircleOff48!!
        }
        _CircleOff48 = ImageVector.Builder(
            name = "CircleOff48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.37f, 4.37f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                lineToRelative(37.5f, 37.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, 1.76f)
                lineTo(37.23f, 39f)
                arcTo(20f, 20f, 0f, false, true, 9f, 10.77f)
                lineTo(4.37f, 6.13f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.76f)
                close()
                moveToRelative(6.4f, 8.17f)
                arcToRelative(17.5f, 17.5f, 0f, false, false, 24.69f, 24.69f)
                lineTo(10.77f, 12.54f)
                close()
                moveTo(24f, 4f)
                arcToRelative(20f, 20f, 0f, false, true, 16.25f, 31.66f)
                lineToRelative(-1.8f, -1.8f)
                arcTo(17.5f, 17.5f, 0f, false, false, 14.14f, 9.54f)
                lineToRelative(-1.79f, -1.8f)
                arcTo(19.9f, 19.9f, 0f, false, true, 24f, 4f)
                close()
            }
        }.build()
        return _CircleOff48!!
    }

@Suppress("ObjectPropertyName")
private var _CircleOff48: ImageVector? = null
