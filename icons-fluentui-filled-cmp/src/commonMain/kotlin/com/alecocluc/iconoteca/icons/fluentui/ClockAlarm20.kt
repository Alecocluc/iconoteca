package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClockAlarm20: ImageVector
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
                moveTo(7.76f, 3.37f)
                arcTo(3.16f, 3.16f, 0f, false, false, 2f, 5.19f)
                curveToRelative(0f, 1.08f, 0.53f, 2.03f, 1.35f, 2.61f)
                arcToRelative(7f, 7f, 0f, false, false, 1.36f, 6.78f)
                lineToRelative(-1.56f, 1.57f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.57f, -1.56f)
                arcToRelative(6.97f, 6.97f, 0f, false, false, 9.16f, 0f)
                lineToRelative(1.57f, 1.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1.56f, -1.57f)
                arcToRelative(6.97f, 6.97f, 0f, false, false, 1.35f, -6.8f)
                arcToRelative(3.17f, 3.17f, 0f, true, false, -4.41f, -4.42f)
                arcToRelative(7f, 7f, 0f, false, false, -4.47f, 0f)
                close()
                moveTo(5.16f, 3f)
                curveToRelative(0.66f, 0f, 1.25f, 0.3f, 1.65f, 0.77f)
                arcToRelative(7.03f, 7.03f, 0f, false, false, -3.06f, 3.07f)
                arcTo(2.2f, 2.2f, 0f, false, true, 5.17f, 3f)
                close()
                moveToRelative(8.02f, 0.76f)
                arcTo(2.16f, 2.16f, 0f, false, true, 17f, 5.18f)
                curveToRelative(0f, 0.66f, -0.3f, 1.25f, -0.76f, 1.65f)
                arcToRelative(7.03f, 7.03f, 0f, false, false, -3.06f, -3.07f)
                close()
                moveTo(9.5f, 6f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(10f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _ClockAlarm20!!
    }

@Suppress("ObjectPropertyName")
private var _ClockAlarm20: ImageVector? = null
