package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlagOff48: ImageVector
    get() {
        if (_FlagOff48 != null) {
            return _FlagOff48!!
        }
        _FlagOff48 = ImageVector.Builder(
            name = "FlagOff48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(31.23f, 33f)
                lineToRelative(10.64f, 10.63f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.76f)
                lineTo(6.13f, 4.37f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -1.76f, 1.76f)
                lineTo(7.5f, 9.27f)
                verticalLineToRelative(33.48f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineTo(33f)
                horizontalLineToRelative(21.23f)
                close()
                moveToRelative(-2.5f, -2.5f)
                horizontalLineTo(10f)
                verticalLineTo(11.77f)
                lineTo(28.73f, 30.5f)
                close()
                moveTo(41.25f, 33f)
                horizontalLineTo(37.6f)
                lineToRelative(-2.5f, -2.5f)
                horizontalLineToRelative(3.68f)
                lineToRelative(-7.54f, -10.26f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.48f)
                lineTo(38.78f, 8.5f)
                horizontalLineTo(13.1f)
                lineTo(10.6f, 6f)
                horizontalLineToRelative(30.65f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1f, 1.99f)
                lineTo(33.8f, 19.5f)
                lineToRelative(8.46f, 11.51f)
                arcTo(1.25f, 1.25f, 0f, false, true, 41.25f, 33f)
                close()
            }
        }.build()
        return _FlagOff48!!
    }

@Suppress("ObjectPropertyName")
private var _FlagOff48: ImageVector? = null
