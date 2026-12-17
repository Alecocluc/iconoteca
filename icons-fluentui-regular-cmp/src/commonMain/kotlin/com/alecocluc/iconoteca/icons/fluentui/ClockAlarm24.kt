package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClockAlarm24: ImageVector
    get() {
        if (_ClockAlarm24 != null) {
            return _ClockAlarm24!!
        }
        _ClockAlarm24 = ImageVector.Builder(
            name = "ClockAlarm24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(12f)
                verticalLineTo(7.75f)
                close()
                moveTo(3.48f, 9.1f)
                arcTo(4f, 4f, 0f, true, true, 9.1f, 3.48f)
                arcToRelative(8.99f, 8.99f, 0f, false, true, 5.8f, 0f)
                arcToRelative(4f, 4f, 0f, true, true, 5.62f, 5.62f)
                arcToRelative(8.99f, 8.99f, 0f, false, true, -1.65f, 8.71f)
                lineToRelative(1.91f, 1.91f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-1.9f, -1.9f)
                arcToRelative(8.96f, 8.96f, 0f, false, true, -11.63f, 0f)
                lineToRelative(-1.91f, 1.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(1.9f, -1.9f)
                arcTo(8.96f, 8.96f, 0f, false, true, 3.49f, 9.1f)
                close()
                moveTo(3.5f, 6f)
                curveToRelative(0f, 0.63f, 0.23f, 1.2f, 0.62f, 1.65f)
                arcToRelative(9.04f, 9.04f, 0f, false, true, 3.53f, -3.53f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 6f)
                close()
                moveToRelative(16.38f, 1.65f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3.53f, -3.53f)
                arcToRelative(9.04f, 9.04f, 0f, false, true, 3.53f, 3.53f)
                close()
                moveTo(4.5f, 12f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -15f, 0f)
                close()
            }
        }.build()
        return _ClockAlarm24!!
    }

@Suppress("ObjectPropertyName")
private var _ClockAlarm24: ImageVector? = null
