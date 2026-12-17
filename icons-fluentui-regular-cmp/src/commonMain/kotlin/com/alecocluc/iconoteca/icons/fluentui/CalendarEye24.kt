package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarEye24: ImageVector
    get() {
        if (_CalendarEye24 != null) {
            return _CalendarEye24!!
        }
        _CalendarEye24 = ImageVector.Builder(
            name = "CalendarEye24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 13f)
                curveToRelative(3.04f, 0f, 5.5f, 3f, 5.5f, 4.5f)
                reflectiveCurveTo(20.54f, 22f, 17.5f, 22f)
                reflectiveCurveTo(12f, 19f, 12f, 17.5f)
                reflectiveCurveToRelative(2.46f, -4.5f, 5.5f, -4.5f)
                close()
                moveToRelative(0.25f, -10f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(6.86f)
                curveToRelative(-0.46f, -0.3f, -0.96f, -0.56f, -1.5f, -0.75f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(-15f)
                verticalLineToRelative(9.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(5.41f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 1.22f, 1.5f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
                moveToRelative(-0.25f, 11.5f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveTo(6.25f, 4.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(7f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(6.25f)
                close()
            }
        }.build()
        return _CalendarEye24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarEye24: ImageVector? = null
