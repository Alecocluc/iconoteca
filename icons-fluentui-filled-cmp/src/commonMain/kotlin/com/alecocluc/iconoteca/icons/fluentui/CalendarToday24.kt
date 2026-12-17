package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CalendarToday24: ImageVector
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
                moveTo(13.25f, 11.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
                moveTo(21f, 8.5f)
                verticalLineToRelative(9.25f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-4f)
                verticalLineTo(19.43f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 1.66f, -2.99f)
                lineToRelative(-2.25f, -2f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.32f, 0f)
                lineToRelative(-2.25f, 2f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 1.66f, 2.99f)
                verticalLineTo(21f)
                horizontalLineToRelative(-4f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(18f)
                close()
                moveTo(12f, 14f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 0f, -4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, 4.5f)
                close()
                moveToRelative(5.75f, -11f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineTo(7f)
                horizontalLineTo(3f)
                verticalLineToRelative(-0.75f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
                moveToRelative(-2.94f, 15.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 0.06f)
                lineToRelative(-1f, -0.89f)
                verticalLineToRelative(3.83f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-3.83f)
                lineToRelative(-1f, 0.9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1f, -1.13f)
                lineToRelative(2.25f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1f, 0f)
                lineToRelative(2.25f, 2f)
                curveToRelative(0.3f, 0.27f, 0.34f, 0.75f, 0.06f, 1.06f)
                close()
            }
        }.build()
        return _CalendarToday24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarToday24: ImageVector? = null
