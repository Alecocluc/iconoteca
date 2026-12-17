package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Snooze20: ImageVector
    get() {
        if (_Snooze20 != null) {
            return _Snooze20!!
        }
        _Snooze20 = ImageVector.Builder(
            name = "Snooze20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4.03f)
                lineToRelative(-4.44f, 6.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.41f, 0.8f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4.03f)
                lineToRelative(4.44f, -6.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.41f, -0.8f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(-6f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.96f)
                lineToRelative(-3.35f, 4.19f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.39f, 0.81f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(5.54f)
                lineToRelative(3.35f, -4.19f)
                arcTo(0.5f, 0.5f, 0f, false, false, 8.5f, 10f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _Snooze20!!
    }

@Suppress("ObjectPropertyName")
private var _Snooze20: ImageVector? = null
