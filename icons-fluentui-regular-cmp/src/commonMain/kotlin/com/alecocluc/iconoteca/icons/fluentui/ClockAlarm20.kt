package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClockAlarm20: ImageVector
    get() {
        if (_ClockAlarm20 != null) {
            return _ClockAlarm20!!
        }
        _ClockAlarm20 = ImageVector.Builder(
            name = "ClockAlarm20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(10f)
                verticalLineTo(6.5f)
                close()
                moveTo(3.35f, 7.8f)
                arcTo(3.19f, 3.19f, 0f, false, true, 5.17f, 2f)
                curveToRelative(1.07f, 0f, 2.02f, 0.54f, 2.6f, 1.37f)
                arcToRelative(7f, 7f, 0f, false, true, 4.46f, 0f)
                arcTo(3.16f, 3.16f, 0f, false, true, 18f, 5.16f)
                curveToRelative(0f, 1.08f, -0.54f, 2.04f, -1.36f, 2.61f)
                arcToRelative(7f, 7f, 0f, false, true, -1.35f, 6.8f)
                lineToRelative(1.56f, 1.57f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.57f, -1.56f)
                arcToRelative(6.97f, 6.97f, 0f, false, true, -9.16f, 0f)
                lineToRelative(-1.57f, 1.56f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(1.56f, -1.57f)
                arcTo(6.97f, 6.97f, 0f, false, true, 3.35f, 7.8f)
                close()
                moveTo(3f, 5.19f)
                curveToRelative(0f, 0.66f, 0.3f, 1.25f, 0.75f, 1.65f)
                arcToRelative(7.03f, 7.03f, 0f, false, true, 3.06f, -3.07f)
                curveTo(6.41f, 3.3f, 5.82f, 3f, 5.17f, 3f)
                curveTo(3.97f, 3f, 3f, 3.98f, 3f, 5.19f)
                close()
                moveToRelative(13.24f, 1.64f)
                arcToRelative(2.17f, 2.17f, 0f, true, false, -3.06f, -3.07f)
                arcToRelative(7.03f, 7.03f, 0f, false, true, 3.06f, 3.07f)
                close()
                moveTo(4f, 10f)
                arcToRelative(6f, 6f, 0f, true, false, 12f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                close()
            }
        }.build()
        return _ClockAlarm20!!
    }

@Suppress("ObjectPropertyName")
private var _ClockAlarm20: ImageVector? = null
