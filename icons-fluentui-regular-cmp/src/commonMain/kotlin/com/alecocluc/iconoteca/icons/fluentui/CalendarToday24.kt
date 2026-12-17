package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarToday24: ImageVector
    get() {
        if (_CalendarToday24 != null) {
            return _CalendarToday24!!
        }
        _CalendarToday24 = ImageVector.Builder(
            name = "CalendarToday24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(-4f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(9.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-4f)
                verticalLineTo(21f)
                horizontalLineToRelative(4f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(6.25f)
                close()
                moveTo(6.25f, 4.5f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(7f)
                horizontalLineToRelative(-15f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                close()
                moveToRelative(7f, 7.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
                moveToRelative(0.5f, 6.56f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1f, -1.12f)
                lineToRelative(-2.25f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1f, 0f)
                lineToRelative(-2.25f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1f, 1.12f)
                lineToRelative(1f, -0.89f)
                verticalLineToRelative(3.83f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.5f, 0f)
                verticalLineToRelative(-3.83f)
                lineToRelative(1f, 0.9f)
                close()
            }
        }.build()
        return _CalendarToday24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarToday24: ImageVector? = null
