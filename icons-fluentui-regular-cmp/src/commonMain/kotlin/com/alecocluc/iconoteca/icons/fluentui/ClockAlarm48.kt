package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClockAlarm48: ImageVector
    get() {
        if (_ClockAlarm48 != null) {
            return _ClockAlarm48!!
        }
        _ClockAlarm48 = ImageVector.Builder(
            name = "ClockAlarm48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 6.5f)
                curveToRelative(1.46f, 0f, 2.78f, 0.57f, 3.76f, 1.49f)
                arcTo(18.08f, 18.08f, 0f, false, false, 8f, 15.76f)
                arcTo(5.5f, 5.5f, 0f, false, true, 12f, 6.5f)
                close()
                moveTo(4f, 12f)
                curveToRelative(0f, 2.5f, 1.15f, 4.74f, 2.95f, 6.2f)
                arcToRelative(17.98f, 17.98f, 0f, false, false, 3.47f, 17.61f)
                lineToRelative(-4.05f, 4.06f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, 1.76f)
                lineToRelative(4.06f, -4.05f)
                arcTo(17.93f, 17.93f, 0f, false, false, 24f, 42f)
                curveToRelative(4.52f, 0f, 8.65f, -1.67f, 11.81f, -4.42f)
                lineToRelative(4.06f, 4.05f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.76f)
                lineToRelative(-4.05f, -4.06f)
                arcToRelative(17.93f, 17.93f, 0f, false, false, 3.47f, -17.6f)
                arcTo(7.98f, 7.98f, 0f, false, false, 36f, 4f)
                arcToRelative(7.98f, 7.98f, 0f, false, false, -6.2f, 2.95f)
                arcToRelative(17.98f, 17.98f, 0f, false, false, -11.6f, 0f)
                arcTo(7.98f, 7.98f, 0f, false, false, 4f, 12f)
                close()
                moveToRelative(37.5f, 0f)
                curveToRelative(0f, 1.46f, -0.57f, 2.78f, -1.49f, 3.76f)
                arcTo(18.08f, 18.08f, 0f, false, false, 32.24f, 8f)
                arcTo(5.5f, 5.5f, 0f, false, true, 41.5f, 12f)
                close()
                moveTo(24f, 8.5f)
                arcToRelative(15.5f, 15.5f, 0f, true, true, 0f, 31f)
                arcToRelative(15.5f, 15.5f, 0f, false, true, 0f, -31f)
                close()
                moveToRelative(0f, 5.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(8f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(24f)
                verticalLineToRelative(-9.75f)
                close()
            }
        }.build()
        return _ClockAlarm48!!
    }

@Suppress("ObjectPropertyName")
private var _ClockAlarm48: ImageVector? = null
