package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarEye24: ImageVector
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
                moveToRelative(3.5f, 0.11f)
                arcTo(6.38f, 6.38f, 0f, false, false, 17.5f, 12f)
                arcToRelative(6.8f, 6.8f, 0f, false, false, -4.58f, 1.96f)
                arcToRelative(7.42f, 7.42f, 0f, false, false, -1.36f, 1.71f)
                arcTo(3.85f, 3.85f, 0f, false, false, 11f, 17.5f)
                curveToRelative(0f, 0.62f, 0.24f, 1.26f, 0.56f, 1.83f)
                arcTo(7.4f, 7.4f, 0f, false, false, 12.88f, 21f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(4.61f)
                close()
                moveToRelative(-3.5f, 1.39f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveToRelative(0.25f, -13f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineTo(7f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.75f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
            }
        }.build()
        return _CalendarEye24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarEye24: ImageVector? = null
