package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarEye32: ImageVector
    get() {
        if (_CalendarEye32 != null) {
            return _CalendarEye32!!
        }
        _CalendarEye32 = ImageVector.Builder(
            name = "CalendarEye32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.5f, 17.5f)
                curveToRelative(4.14f, 0f, 7.5f, 4f, 7.5f, 6f)
                reflectiveCurveToRelative(-3.36f, 6f, -7.5f, 6f)
                curveToRelative(-4.14f, 0f, -7.5f, -4f, -7.5f, -6f)
                reflectiveCurveToRelative(3.36f, -6f, 7.5f, -6f)
                close()
                moveToRelative(5.5f, 0.46f)
                arcTo(9.2f, 9.2f, 0f, false, false, 23.5f, 16f)
                arcToRelative(9.5f, 9.5f, 0f, false, false, -6.32f, 2.65f)
                curveToRelative(-0.78f, 0.71f, -1.43f, 1.52f, -1.89f, 2.32f)
                curveToRelative(-0.44f, 0.77f, -0.79f, 1.66f, -0.79f, 2.53f)
                curveToRelative(0f, 0.87f, 0.35f, 1.76f, 0.8f, 2.53f)
                arcTo(10.09f, 10.09f, 0f, false, false, 17.94f, 29f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineTo(11f)
                horizontalLineToRelative(26f)
                verticalLineToRelative(6.96f)
                close()
                moveToRelative(-5.5f, 1.54f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                close()
                moveToRelative(1f, -18f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineTo(9f)
                horizontalLineTo(3f)
                verticalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                close()
            }
        }.build()
        return _CalendarEye32!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarEye32: ImageVector? = null
