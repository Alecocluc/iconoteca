package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarDay28: ImageVector
    get() {
        if (_CalendarDay28 != null) {
            return _CalendarDay28!!
        }
        _CalendarDay28 = ImageVector.Builder(
            name = "CalendarDay28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.75f, 3f)
                curveTo(23.55f, 3f, 25f, 4.46f, 25f, 6.25f)
                verticalLineToRelative(15.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 21.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(15.5f)
                close()
                moveTo(19f, 12f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 0.88f)
                verticalLineTo(19f)
                arcToRelative(1f, 1f, 0f, false, false, 0.88f, 1f)
                horizontalLineTo(19f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -0.88f)
                verticalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, false, -0.88f, -1f)
                horizontalLineTo(19f)
                close()
                moveToRelative(-0.5f, 1.5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(9f)
                close()
                moveTo(19f, 8f)
                horizontalLineTo(8.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(10.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(19f)
                close()
            }
        }.build()
        return _CalendarDay28!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarDay28: ImageVector? = null
