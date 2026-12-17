package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.ClockAlarm32: ImageVector
    get() {
        if (_ClockAlarm32 != null) {
            return _ClockAlarm32!!
        }
        _ClockAlarm32 = ImageVector.Builder(
            name = "ClockAlarm32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(16f)
                verticalLineTo(9.5f)
                close()
                moveTo(3f, 8f)
                arcToRelative(5f, 5f, 0f, false, true, 8.8f, -3.25f)
                arcToRelative(11.97f, 11.97f, 0f, false, true, 8.4f, 0f)
                arcToRelative(4.99f, 4.99f, 0f, true, true, 7.05f, 7.05f)
                arcToRelative(11.98f, 11.98f, 0f, false, true, -2.42f, 12.33f)
                reflectiveCurveToRelative(0.02f, 0f, 0.02f, 0.02f)
                lineToRelative(3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-3f, -3f)
                lineToRelative(-0.02f, -0.02f)
                arcToRelative(11.96f, 11.96f, 0f, false, true, -16.26f, 0f)
                reflectiveCurveToRelative(0f, 0.02f, -0.02f, 0.02f)
                lineToRelative(-3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(3f, -3f)
                lineToRelative(0.02f, -0.02f)
                arcTo(11.96f, 11.96f, 0f, false, true, 4.75f, 11.8f)
                arcTo(4.99f, 4.99f, 0f, false, true, 3f, 8f)
                close()
                moveToRelative(1f, 0f)
                curveToRelative(0f, 1.1f, 0.45f, 2.1f, 1.17f, 2.83f)
                arcToRelative(12.05f, 12.05f, 0f, false, true, 5.66f, -5.66f)
                arcTo(3.99f, 3.99f, 0f, false, false, 4f, 8f)
                close()
                moveToRelative(24f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -6.83f, -2.83f)
                arcToRelative(12.05f, 12.05f, 0f, false, true, 5.66f, 5.66f)
                arcTo(3.99f, 3.99f, 0f, false, false, 28f, 8f)
                close()
                moveTo(16f, 27f)
                arcToRelative(11f, 11f, 0f, true, false, 0f, -22f)
                arcToRelative(11f, 11f, 0f, false, false, 0f, 22f)
                close()
            }
        }.build()
        return _ClockAlarm32!!
    }

@Suppress("ObjectPropertyName")
private var _ClockAlarm32: ImageVector? = null
