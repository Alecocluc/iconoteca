package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.CalendarEdit32: ImageVector
    get() {
        if (_CalendarEdit32 != null) {
            return _CalendarEdit32!!
        }
        _CalendarEdit32 = ImageVector.Builder(
            name = "CalendarEdit32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.94f, 28f)
                lineToRelative(-0.26f, 1f)
                horizontalLineTo(7.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7.5f, 3f)
                horizontalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(7.09f)
                arcToRelative(4.4f, 4.4f, 0f, false, false, -1f, -0.1f)
                verticalLineTo(11f)
                horizontalLineTo(4f)
                verticalLineToRelative(13.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 7.5f, 28f)
                horizontalLineToRelative(7.44f)
                close()
                moveTo(4f, 10f)
                horizontalLineToRelative(24f)
                verticalLineTo(7.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 24.5f, 4f)
                horizontalLineToRelative(-17f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4f, 7.5f)
                verticalLineTo(10f)
                close()
                moveToRelative(17.53f, 19.47f)
                lineToRelative(8.61f, -8.55f)
                arcToRelative(2.88f, 2.88f, 0f, true, false, -4.07f, -4.07f)
                lineToRelative(-8.56f, 8.64f)
                curveToRelative(-0.34f, 0.33f, -0.57f, 0.75f, -0.7f, 1.2f)
                lineToRelative(-0.78f, 3.06f)
                arcToRelative(1f, 1f, 0f, false, false, 1.22f, 1.22f)
                lineToRelative(3.02f, -0.78f)
                curveToRelative(0.48f, -0.13f, 0.91f, -0.37f, 1.26f, -0.72f)
                close()
                moveTo(11f, 16.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveToRelative(5f, 1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(8f, -1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveTo(9.5f, 24f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(8f, -1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
            }
        }.build()
        return _CalendarEdit32!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarEdit32: ImageVector? = null
