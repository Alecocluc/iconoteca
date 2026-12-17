package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarArrowCounterclockwise24: ImageVector
    get() {
        if (_CalendarArrowCounterclockwise24 != null) {
            return _CalendarArrowCounterclockwise24!!
        }
        _CalendarArrowCounterclockwise24 = ImageVector.Builder(
            name = "CalendarArrowCounterclockwise24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 17.75f)
                verticalLineTo(8.5f)
                horizontalLineTo(7.48f)
                curveToRelative(0.08f, 0.53f, -0.09f, 1.08f, -0.5f, 1.49f)
                lineToRelative(-2f, 2f)
                curveToRelative(-0.53f, 0.54f, -1.33f, 0.65f, -1.98f, 0.34f)
                verticalLineToRelative(5.42f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                close()
                moveToRelative(-15f, -1.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.5f, 0f)
                close()
                moveToRelative(4.75f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.5f, 0f)
                close()
                moveTo(6f, 11.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.5f, 0f)
                close()
                moveToRelative(4.75f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.5f, 0f)
                close()
                moveToRelative(4.75f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.5f, 0f)
                close()
                moveTo(21f, 7f)
                verticalLineToRelative(-0.75f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(2.69f)
                lineToRelative(-0.72f, -0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(2f, 2f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(2f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-0.72f, 0.72f)
                verticalLineTo(7f)
                horizontalLineTo(21f)
                close()
            }
        }.build()
        return _CalendarArrowCounterclockwise24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarArrowCounterclockwise24: ImageVector? = null
