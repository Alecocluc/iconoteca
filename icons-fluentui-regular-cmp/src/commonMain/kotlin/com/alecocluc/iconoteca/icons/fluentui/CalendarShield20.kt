package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarShield20: ImageVector
    get() {
        if (_CalendarShield20 != null) {
            return _CalendarShield20!!
        }
        _CalendarShield20 = ImageVector.Builder(
            name = "CalendarShield20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(5.03f)
                arcToRelative(5.81f, 5.81f, 0f, false, true, -0.7f, -1f)
                horizontalLineTo(5.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4f, 14.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(1.23f)
                curveToRelative(0.33f, 0.2f, 0.66f, 0.32f, 1f, 0.38f)
                verticalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(0f, 1f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(6f)
                horizontalLineTo(4f)
                verticalLineToRelative(-0.5f)
                curveTo(4f, 4.67f, 4.67f, 4f, 5.5f, 4f)
                close()
                moveTo(17f, 9.62f)
                arcToRelative(4.06f, 4.06f, 0f, false, true, -1f, -0.27f)
                arcToRelative(5.16f, 5.16f, 0f, false, true, -1.72f, -1.23f)
                arcToRelative(0.39f, 0.39f, 0f, false, false, -0.56f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -3.32f, 1.55f)
                arcToRelative(0.4f, 0.4f, 0f, false, false, -0.4f, 0.41f)
                verticalLineToRelative(2.77f)
                arcTo(5.5f, 5.5f, 0f, false, false, 11.01f, 16f)
                curveToRelative(0.27f, 0.37f, 0.6f, 0.7f, 0.99f, 1f)
                curveToRelative(0.52f, 0.4f, 1.15f, 0.73f, 1.87f, 0.98f)
                curveToRelative(0.09f, 0.03f, 0.17f, 0.03f, 0.26f, 0f)
                curveToRelative(2.56f, -0.89f, 3.87f, -2.71f, 3.87f, -5.4f)
                verticalLineTo(10f)
                arcToRelative(0.4f, 0.4f, 0f, false, false, -0.4f, -0.33f)
                curveToRelative(-0.2f, 0f, -0.4f, -0.02f, -0.6f, -0.05f)
                close()
            }
        }.build()
        return _CalendarShield20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarShield20: ImageVector? = null
