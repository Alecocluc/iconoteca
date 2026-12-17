package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarArrowRepeatAll24: ImageVector
    get() {
        if (_CalendarArrowRepeatAll24 != null) {
            return _CalendarArrowRepeatAll24!!
        }
        _CalendarArrowRepeatAll24 = ImageVector.Builder(
            name = "CalendarArrowRepeatAll24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 14.19f)
                verticalLineTo(8.5f)
                horizontalLineTo(3f)
                verticalLineToRelative(9.25f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineTo(12f)
                verticalLineToRelative(-0.02f)
                curveToRelative(-0.46f, -0.06f, -0.9f, -0.31f, -1.18f, -0.72f)
                curveToRelative(-0.57f, -0.81f, -0.82f, -1.9f, -0.82f, -2.76f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, -4.5f)
                horizontalLineToRelative(0.52f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 2.97f, -0.99f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.24f, 0.24f, 0.4f, 0.54f, 0.47f, 0.85f)
                curveToRelative(0.33f, -0.17f, 0.7f, -0.22f, 1.04f, -0.17f)
                close()
                moveToRelative(0f, -7.94f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineTo(7f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(-0.75f)
                close()
                moveToRelative(-3.72f, 6.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(0.22f, 0.22f)
                horizontalLineTo(14.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -2.86f, 5.51f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.22f, -0.86f)
                arcToRelative(2f, 2f, 0f, false, true, 1.64f, -3.15f)
                horizontalLineToRelative(1.94f)
                lineToRelative(-0.22f, 0.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(1.5f, -1.5f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-1.5f, -1.5f)
                close()
                moveToRelative(4.08f, 2.77f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.22f, 0.86f)
                arcToRelative(2f, 2f, 0f, false, true, -1.64f, 3.15f)
                horizontalLineToRelative(-1.94f)
                lineToRelative(0.22f, -0.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-1.5f, 1.5f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(1.5f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineToRelative(-0.22f, -0.22f)
                horizontalLineToRelative(1.94f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 2.86f, -5.51f)
                close()
            }
        }.build()
        return _CalendarArrowRepeatAll24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarArrowRepeatAll24: ImageVector? = null
