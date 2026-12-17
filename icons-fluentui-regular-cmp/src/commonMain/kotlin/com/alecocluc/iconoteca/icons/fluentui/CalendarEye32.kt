package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarEye32: ImageVector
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
                moveToRelative(1f, -14.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(10.46f)
                curveToRelative(-0.6f, -0.45f, -1.27f, -0.86f, -2f, -1.19f)
                verticalLineTo(11f)
                horizontalLineTo(5f)
                verticalLineToRelative(13.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 7.5f, 27f)
                horizontalLineToRelative(8.44f)
                arcToRelative(10.67f, 10.67f, 0f, false, false, 2.01f, 2f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                close()
                moveToRelative(-1f, 16.5f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                close()
                moveTo(7.5f, 5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5f, 7.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(22f)
                verticalLineTo(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 24.5f, 5f)
                horizontalLineToRelative(-17f)
                close()
            }
        }.build()
        return _CalendarEye32!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarEye32: ImageVector? = null
