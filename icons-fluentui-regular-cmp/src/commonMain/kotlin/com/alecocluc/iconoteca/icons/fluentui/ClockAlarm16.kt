package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClockAlarm16: ImageVector
    get() {
        if (_ClockAlarm16 != null) {
            return _ClockAlarm16!!
        }
        _ClockAlarm16 = ImageVector.Builder(
            name = "ClockAlarm16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(8f)
                verticalLineTo(6f)
                close()
                moveTo(2f, 4.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 4.62f, -1.33f)
                arcToRelative(5.51f, 5.51f, 0f, false, true, 2.76f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 3.72f, 3.25f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, -0.87f, 5.6f)
                lineToRelative(1.12f, 1.13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.13f, -1.12f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, -7.04f, 0f)
                lineToRelative(-1.13f, 1.12f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(1.12f, -1.13f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, -0.87f, -5.6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 4.5f)
                close()
                moveTo(4.5f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.11f, 2.5f)
                arcToRelative(5.52f, 5.52f, 0f, false, true, 2.25f, -1.97f)
                arcTo(1.5f, 1.5f, 0f, false, false, 4.5f, 3f)
                close()
                moveToRelative(5.86f, 0.53f)
                curveToRelative(0.92f, 0.44f, 1.7f, 1.12f, 2.25f, 1.97f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -2.26f, -1.98f)
                close()
                moveTo(8f, 4f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, -9f)
                close()
            }
        }.build()
        return _ClockAlarm16!!
    }

@Suppress("ObjectPropertyName")
private var _ClockAlarm16: ImageVector? = null
