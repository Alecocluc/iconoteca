package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DialpadOff20: ImageVector
    get() {
        if (_DialpadOff20 != null) {
            return _DialpadOff20!!
        }
        _DialpadOff20 = ImageVector.Builder(
            name = "DialpadOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(4.2f, 4.22f)
                arcTo(1f, 1f, 0f, false, false, 5f, 8f)
                arcToRelative(1f, 1f, 0f, true, false, 1.93f, -0.36f)
                lineToRelative(3.43f, 3.43f)
                arcToRelative(1f, 1f, 0f, true, false, 0.57f, 0.57f)
                lineToRelative(6.22f, 6.21f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveTo(15f, 12f)
                arcToRelative(1f, 1f, 0f, false, true, -0.23f, 0.64f)
                lineToRelative(-1.41f, -1.4f)
                arcTo(1f, 1f, 0f, false, true, 15f, 12f)
                close()
                moveToRelative(-4f, -4f)
                arcToRelative(1f, 1f, 0f, false, true, -0.23f, 0.64f)
                lineToRelative(-1.41f, -1.4f)
                arcTo(1f, 1f, 0f, false, true, 11f, 8f)
                close()
                moveTo(7f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, -0.23f, 0.64f)
                lineToRelative(-1.41f, -1.4f)
                arcTo(1f, 1f, 0f, false, true, 7f, 4f)
                close()
                moveToRelative(0f, 8f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(3f, -7f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(1f, 11f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(3f, -11f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(1f, 3f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
            }
        }.build()
        return _DialpadOff20!!
    }

@Suppress("ObjectPropertyName")
private var _DialpadOff20: ImageVector? = null
