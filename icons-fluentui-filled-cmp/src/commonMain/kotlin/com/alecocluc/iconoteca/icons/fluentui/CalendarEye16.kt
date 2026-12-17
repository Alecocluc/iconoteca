package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarEye16: ImageVector
    get() {
        if (_CalendarEye16 != null) {
            return _CalendarEye16!!
        }
        _CalendarEye16 = ImageVector.Builder(
            name = "CalendarEye16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 8f)
                curveToRelative(2.76f, 0f, 4.5f, 2.3f, 4.5f, 3.5f)
                curveToRelative(0f, 1.18f, -1.74f, 3.5f, -4.5f, 3.5f)
                reflectiveCurveTo(7f, 12.7f, 7f, 11.5f)
                curveTo(7f, 10.32f, 8.74f, 8f, 11.5f, 8f)
                close()
                moveToRelative(2.5f, -0.43f)
                arcToRelative(5.74f, 5.74f, 0f, false, false, -6.47f, 1f)
                curveToRelative(-0.46f, 0.44f, -0.84f, 0.93f, -1.1f, 1.41f)
                curveToRelative(-0.25f, 0.47f, -0.43f, 1f, -0.43f, 1.52f)
                curveToRelative(0f, 0.82f, 0.45f, 1.74f, 1.12f, 2.5f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(1.57f)
                close()
                moveToRelative(-1.54f, 1.62f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -1.92f, 4.62f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 1.92f, -4.62f)
                close()
                moveToRelative(-0.96f, 0.81f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveToRelative(0f, -8f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineTo(5f)
                horizontalLineTo(2f)
                verticalLineToRelative(-0.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                close()
            }
        }.build()
        return _CalendarEye16!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarEye16: ImageVector? = null
