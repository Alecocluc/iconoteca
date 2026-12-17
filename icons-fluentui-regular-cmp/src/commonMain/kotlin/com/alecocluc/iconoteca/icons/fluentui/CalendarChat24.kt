package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarChat24: ImageVector
    get() {
        if (_CalendarChat24 != null) {
            return _CalendarChat24!!
        }
        _CalendarChat24 = ImageVector.Builder(
            name = "CalendarChat24",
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
                verticalLineToRelative(5.77f)
                curveToRelative(-0.46f, -0.3f, -0.97f, -0.53f, -1.5f, -0.7f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(-15f)
                verticalLineToRelative(9.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(5.06f)
                curveToRelative(0.09f, 0.26f, 0.19f, 0.52f, 0.3f, 0.76f)
                lineToRelative(-0.22f, 0.74f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
                moveToRelative(0f, 1.5f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(7f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                close()
                moveToRelative(1.75f, 7.87f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -4.67f, 9.94f)
                lineToRelative(-2.18f, 0.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, -0.62f)
                lineToRelative(0.67f, -2.2f)
                arcTo(5.5f, 5.5f, 0f, false, true, 17.48f, 12f)
                lineToRelative(0.02f, 0.01f)
                curveToRelative(0.7f, 0f, 1.38f, 0.13f, 2f, 0.37f)
                close()
                moveToRelative(0f, 4.63f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(4f)
                close()
                moveToRelative(-4f, 2f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                close()
            }
        }.build()
        return _CalendarChat24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarChat24: ImageVector? = null
