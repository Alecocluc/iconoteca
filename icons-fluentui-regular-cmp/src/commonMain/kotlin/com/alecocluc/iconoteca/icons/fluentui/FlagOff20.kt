package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlagOff20: ImageVector
    get() {
        if (_FlagOff20 != null) {
            return _FlagOff20!!
        }
        _FlagOff20 = ImageVector.Builder(
            name = "FlagOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(4f, 4.71f)
                verticalLineTo(17.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(13f)
                horizontalLineToRelative(7.3f)
                lineToRelative(4.85f, 4.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveTo(11.3f, 12f)
                horizontalLineTo(5f)
                verticalLineTo(5.7f)
                lineToRelative(6.3f, 6.3f)
                close()
                moveToRelative(4.28f, 0f)
                horizontalLineToRelative(-1.45f)
                lineToRelative(1f, 1f)
                horizontalLineToRelative(1.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.42f, -0.78f)
                lineTo(14.1f, 8f)
                lineToRelative(2.82f, -4.22f)
                arcTo(0.5f, 0.5f, 0f, false, false, 16.5f, 3f)
                horizontalLineTo(5.12f)
                lineToRelative(1f, 1f)
                horizontalLineToRelative(9.45f)
                lineToRelative(-2.49f, 3.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.56f)
                lineTo(15.57f, 12f)
                close()
            }
        }.build()
        return _FlagOff20!!
    }

@Suppress("ObjectPropertyName")
private var _FlagOff20: ImageVector? = null
