package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarLink28: ImageVector
    get() {
        if (_CalendarLink28 != null) {
            return _CalendarLink28!!
        }
        _CalendarLink28 = ImageVector.Builder(
            name = "CalendarLink28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25f, 9.5f)
                verticalLineToRelative(8.33f)
                arcToRelative(4.74f, 4.74f, 0f, false, false, -1.75f, -0.33f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, -3.87f, 7.5f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 21.75f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(22f)
                close()
                moveTo(21.75f, 3f)
                curveTo(23.55f, 3f, 25f, 4.46f, 25f, 6.25f)
                verticalLineTo(8f)
                horizontalLineTo(3f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(15.5f)
                close()
                moveToRelative(-4f, 17f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, 4.5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, 0f, -7.5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-0.5f)
                close()
                moveTo(17f, 22.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(6.25f, 2.25f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, -4.5f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, 0f, 7.5f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(0.5f)
                close()
            }
        }.build()
        return _CalendarLink28!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarLink28: ImageVector? = null
