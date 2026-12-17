package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlagOff16: ImageVector
    get() {
        if (_FlagOff16 != null) {
            return _FlagOff16!!
        }
        _FlagOff16 = ImageVector.Builder(
            name = "FlagOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(9.3f, 10f)
                lineToRelative(4.85f, 4.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(3f, 3.71f)
                verticalLineToRelative(9.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(10f)
                horizontalLineToRelative(5.3f)
                close()
                moveToRelative(-1f, -1f)
                horizontalLineTo(4f)
                verticalLineTo(4.7f)
                lineTo(8.3f, 9f)
                close()
                moveToRelative(3.73f, 0f)
                horizontalLineToRelative(-0.9f)
                lineToRelative(1f, 1f)
                horizontalLineTo(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.4f, -0.8f)
                lineTo(11.12f, 6f)
                lineToRelative(2.3f, -3.2f)
                arcTo(0.5f, 0.5f, 0f, false, false, 13f, 2f)
                horizontalLineTo(4.12f)
                lineToRelative(1f, 1f)
                horizontalLineToRelative(6.9f)
                lineTo(10.1f, 5.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.6f)
                lineTo(12.03f, 9f)
                close()
            }
        }.build()
        return _FlagOff16!!
    }

@Suppress("ObjectPropertyName")
private var _FlagOff16: ImageVector? = null
