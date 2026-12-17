package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClockAlarm32: ImageVector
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
                moveTo(8f, 3f)
                curveToRelative(1.52f, 0f, 2.89f, 0.68f, 3.8f, 1.75f)
                arcToRelative(11.97f, 11.97f, 0f, false, true, 8.4f, 0f)
                arcToRelative(4.99f, 4.99f, 0f, true, true, 7.05f, 7.05f)
                arcToRelative(11.98f, 11.98f, 0f, false, true, -2.09f, 11.95f)
                lineToRelative(2.55f, 2.54f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.42f)
                lineToRelative(-2.54f, -2.55f)
                arcToRelative(11.95f, 11.95f, 0f, false, true, -15.5f, 0f)
                lineToRelative(-2.54f, 2.55f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -1.42f)
                lineToRelative(2.55f, -2.54f)
                arcTo(11.95f, 11.95f, 0f, false, true, 4.75f, 11.8f)
                arcTo(4.99f, 4.99f, 0f, false, true, 8f, 3f)
                close()
                moveTo(5.67f, 9.89f)
                arcToRelative(12.06f, 12.06f, 0f, false, true, 4.22f, -4.22f)
                arcToRelative(3f, 3f, 0f, false, false, -4.22f, 4.22f)
                close()
                moveToRelative(16.44f, -4.22f)
                arcToRelative(12.06f, 12.06f, 0f, false, true, 4.22f, 4.22f)
                arcToRelative(3f, 3f, 0f, false, false, -4.22f, -4.22f)
                close()
                moveTo(16f, 10f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-6f)
                close()
            }
        }.build()
        return _ClockAlarm32!!
    }

@Suppress("ObjectPropertyName")
private var _ClockAlarm32: ImageVector? = null
