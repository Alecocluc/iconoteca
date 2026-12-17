package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarEye20: ImageVector
    get() {
        if (_CalendarEye20 != null) {
            return _CalendarEye20!!
        }
        _CalendarEye20 = ImageVector.Builder(
            name = "CalendarEye20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 11f)
                curveToRelative(2.76f, 0f, 4.5f, 2.3f, 4.5f, 3.5f)
                curveToRelative(0f, 1.18f, -1.74f, 3.5f, -4.5f, 3.5f)
                reflectiveCurveTo(10f, 15.7f, 10f, 14.5f)
                curveToRelative(0f, -1.18f, 1.74f, -3.5f, 4.5f, -3.5f)
                close()
                moveToRelative(0f, -8f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineToRelative(5.07f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, -1f, -0.37f)
                verticalLineTo(7f)
                horizontalLineTo(4f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(3.92f)
                curveToRelative(0.19f, 0.35f, 0.42f, 0.69f, 0.7f, 1f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(0.96f, 9.19f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -1.92f, 4.62f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 1.92f, -4.62f)
                close()
                moveToRelative(-0.96f, 0.81f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveToRelative(-9f, -9f)
                curveTo(4.67f, 4f, 4f, 4.67f, 4f, 5.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                close()
            }
        }.build()
        return _CalendarEye20!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarEye20: ImageVector? = null
