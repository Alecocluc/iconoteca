package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarWeekNumbers24: ImageVector
    get() {
        if (_CalendarWeekNumbers24 != null) {
            return _CalendarWeekNumbers24!!
        }
        _CalendarWeekNumbers24 = ImageVector.Builder(
            name = "CalendarWeekNumbers24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 3f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
                moveTo(8.49f, 7.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.49f, 0.1f)
                verticalLineToRelative(1.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, -0.1f)
                verticalLineToRelative(-1.1f)
                close()
                moveToRelative(0f, 7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.49f, 0.1f)
                verticalLineToRelative(1.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, -0.1f)
                verticalLineToRelative(-1.1f)
                close()
                moveToRelative(-0.73f, -4.48f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                lineTo(7f, 12.57f)
                verticalLineToRelative(0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, -0.1f)
                verticalLineToRelative(-1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.74f, -0.65f)
                close()
            }
        }.build()
        return _CalendarWeekNumbers24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarWeekNumbers24: ImageVector? = null
