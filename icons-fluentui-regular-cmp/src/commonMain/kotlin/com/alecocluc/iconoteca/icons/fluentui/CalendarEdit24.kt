package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CalendarEdit24: ImageVector
    get() {
        if (_CalendarEdit24 != null) {
            return _CalendarEdit24!!
        }
        _CalendarEdit24 = ImageVector.Builder(
            name = "CalendarEdit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 3f)
                curveTo(19.55f, 3f, 21f, 4.45f, 21f, 6.25f)
                verticalLineToRelative(4.76f)
                arcToRelative(3.3f, 3.3f, 0f, false, false, -1.5f, 0.22f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(-15f)
                verticalLineToRelative(9.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(5.29f)
                lineToRelative(-0.02f, 0.08f)
                lineToRelative(-0.36f, 1.42f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.45f, 3f, 6.25f, 3f)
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
                moveTo(13.2f, 18.57f)
                lineToRelative(5.9f, -5.9f)
                arcToRelative(2.29f, 2.29f, 0f, false, true, 3.23f, 3.23f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.35f, 0.35f, -0.78f, 0.6f, -1.25f, 0.7f)
                lineToRelative(-1.83f, 0.47f)
                curveToRelative(-0.8f, 0.2f, -1.52f, -0.53f, -1.32f, -1.32f)
                lineToRelative(0.46f, -1.83f)
                curveToRelative(0.12f, -0.47f, 0.36f, -0.9f, 0.7f, -1.25f)
                close()
                moveTo(9f, 15.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                close()
                moveToRelative(4.25f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                close()
                moveToRelative(-4.25f, -4f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                close()
                moveToRelative(4.25f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                close()
                moveToRelative(4.25f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                close()
            }
        }.build()
        return _CalendarEdit24!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarEdit24: ImageVector? = null
