package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarPhone16: ImageVector
    get() {
        if (_CalendarPhone16 != null) {
            return _CalendarPhone16!!
        }
        _CalendarPhone16 = ImageVector.Builder(
            name = "CalendarPhone16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 14f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(8.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 8f, 8.75f)
                verticalLineTo(14f)
                close()
                moveToRelative(6f, -9.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-0.5f)
                close()
                moveTo(9f, 8.75f)
                curveTo(9f, 7.78f, 9.78f, 7f, 10.75f, 7f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-2.5f)
                curveTo(9.78f, 16f, 9f, 15.22f, 9f, 14.25f)
                verticalLineToRelative(-5.5f)
                close()
                moveTo(11.5f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1f)
                close()
            }
        }.build()
        return _CalendarPhone16!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarPhone16: ImageVector? = null
