package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClockAlarm24: ImageVector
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
                moveTo(9.1f, 3.48f)
                arcTo(4f, 4f, 0f, true, false, 3.48f, 9.1f)
                arcToRelative(8.99f, 8.99f, 0f, false, false, 1.65f, 8.71f)
                lineToRelative(-1.91f, 1.91f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(1.9f, -1.9f)
                arcToRelative(8.96f, 8.96f, 0f, false, false, 11.63f, 0f)
                lineToRelative(1.91f, 1.9f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-1.9f, -1.9f)
                arcToRelative(8.96f, 8.96f, 0f, false, false, 1.64f, -8.72f)
                arcToRelative(4f, 4f, 0f, true, false, -5.62f, -5.62f)
                arcToRelative(8.99f, 8.99f, 0f, false, false, -5.8f, 0f)
                close()
                moveTo(6f, 3.5f)
                curveToRelative(0.63f, 0f, 1.2f, 0.23f, 1.65f, 0.62f)
                arcToRelative(9.04f, 9.04f, 0f, false, false, -3.53f, 3.53f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6f, 3.5f)
                close()
                moveToRelative(10.35f, 0.62f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.53f, 3.53f)
                arcToRelative(9.04f, 9.04f, 0f, false, false, -3.53f, -3.53f)
                close()
                moveTo(11.25f, 7f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(12f)
                horizontalLineToRelative(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _ClockAlarm24!!
    }

@Suppress("ObjectPropertyName")
private var _ClockAlarm24: ImageVector? = null
