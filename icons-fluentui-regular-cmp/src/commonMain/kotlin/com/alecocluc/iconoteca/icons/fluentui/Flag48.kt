package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Flag48: ImageVector
    get() {
        if (_Flag48 != null) {
            return _Flag48!!
        }
        _Flag48 = ImageVector.Builder(
            name = "Flag48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 7.25f)
                curveTo(7.5f, 6.56f, 8.06f, 6f, 8.75f, 6f)
                horizontalLineToRelative(32.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1f, 1.99f)
                lineTo(33.8f, 19.5f)
                lineToRelative(8.46f, 11.51f)
                arcTo(1.25f, 1.25f, 0f, false, true, 41.25f, 33f)
                horizontalLineTo(10f)
                verticalLineToRelative(9.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineTo(7.25f)
                close()
                moveTo(10f, 30.5f)
                horizontalLineToRelative(28.78f)
                lineToRelative(-7.54f, -10.26f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.48f)
                lineTo(38.78f, 8.5f)
                horizontalLineTo(10f)
                verticalLineToRelative(22f)
                close()
            }
        }.build()
        return _Flag48!!
    }

@Suppress("ObjectPropertyName")
private var _Flag48: ImageVector? = null
