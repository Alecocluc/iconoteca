package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClockAlarm32: ImageVector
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
                moveTo(16f, 10f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-7f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                close()
                moveTo(3f, 8f)
                curveToRelative(0f, 1.52f, 0.68f, 2.89f, 1.75f, 3.8f)
                arcToRelative(11.97f, 11.97f, 0f, false, false, 2.09f, 11.95f)
                lineToRelative(-2.55f, 2.54f)
                arcToRelative(1f, 1f, 0f, true, false, 1.42f, 1.42f)
                lineToRelative(2.54f, -2.55f)
                arcToRelative(11.95f, 11.95f, 0f, false, false, 15.5f, 0f)
                lineToRelative(2.54f, 2.55f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.42f)
                lineToRelative(-2.55f, -2.54f)
                arcToRelative(11.95f, 11.95f, 0f, false, false, 2.09f, -11.95f)
                arcToRelative(4.99f, 4.99f, 0f, true, false, -7.05f, -7.05f)
                arcToRelative(11.97f, 11.97f, 0f, false, false, -8.4f, 0f)
                arcTo(4.99f, 4.99f, 0f, false, false, 3f, 8f)
                close()
                moveToRelative(2f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 4.89f, -2.33f)
                arcToRelative(12.06f, 12.06f, 0f, false, false, -4.22f, 4.22f)
                arcTo(2.99f, 2.99f, 0f, false, true, 5f, 8f)
                close()
                moveToRelative(22f, 0f)
                curveToRelative(0f, 0.72f, -0.25f, 1.37f, -0.67f, 1.89f)
                arcToRelative(12.06f, 12.06f, 0f, false, false, -4.22f, -4.22f)
                arcTo(3f, 3f, 0f, false, true, 27f, 8f)
                close()
                moveTo(16f, 6f)
                arcToRelative(10f, 10f, 0f, true, true, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -20f)
                close()
            }
        }.build()
        return _ClockAlarm32!!
    }

@Suppress("ObjectPropertyName")
private var _ClockAlarm32: ImageVector? = null
