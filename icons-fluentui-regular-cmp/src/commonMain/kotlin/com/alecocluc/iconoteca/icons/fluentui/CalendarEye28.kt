package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarEye28: ImageVector
    get() {
        if (_CalendarEye28 != null) {
            return _CalendarEye28!!
        }
        _CalendarEye28 = ImageVector.Builder(
            name = "CalendarEye28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.5f, 15f)
                curveToRelative(3.59f, 0f, 6.5f, 3.67f, 6.5f, 5.5f)
                reflectiveCurveTo(24.09f, 26f, 20.5f, 26f)
                reflectiveCurveTo(14f, 22.33f, 14f, 20.5f)
                reflectiveCurveToRelative(2.91f, -5.5f, 6.5f, -5.5f)
                close()
                moveToRelative(1.25f, -12f)
                curveTo(23.55f, 3f, 25f, 4.46f, 25f, 6.25f)
                verticalLineToRelative(9.4f)
                arcToRelative(8.58f, 8.58f, 0f, false, false, -1.5f, -0.93f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(-19f)
                verticalLineToRelative(12.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(7.95f)
                arcToRelative(9.26f, 9.26f, 0f, false, false, 1.38f, 1.5f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 21.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(15.5f)
                close()
                moveTo(20.5f, 17f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -4f)
                close()
                moveTo(6.25f, 4.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(8f)
                horizontalLineToRelative(19f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(6.25f)
                close()
            }
        }.build()
        return _CalendarEye28!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarEye28: ImageVector? = null
