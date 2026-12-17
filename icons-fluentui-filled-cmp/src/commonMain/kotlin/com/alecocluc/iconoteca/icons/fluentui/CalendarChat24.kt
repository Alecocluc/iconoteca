package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarChat24: ImageVector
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
                moveTo(21f, 8.5f)
                verticalLineToRelative(3.52f)
                arcToRelative(6.48f, 6.48f, 0f, false, false, -10f, 5.48f)
                curveToRelative(0f, 0.99f, 0.22f, 1.92f, 0.61f, 2.76f)
                lineToRelative(-0.22f, 0.74f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(18f)
                close()
                moveTo(17.75f, 3f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineTo(7f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.75f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
                moveTo(21f, 13.26f)
                arcTo(5.48f, 5.48f, 0f, false, false, 17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -4.81f, 8.17f)
                lineToRelative(-0.67f, 2.19f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.63f, 0.62f)
                lineToRelative(2.18f, -0.67f)
                arcTo(5.5f, 5.5f, 0f, false, false, 21f, 13.25f)
                close()
                moveTo(15.5f, 17f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(2f, 2f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                close()
            }
        }.build()
        return _CalendarChat24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarChat24: ImageVector? = null
