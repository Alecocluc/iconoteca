package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.FlagOff32: ImageVector
    get() {
        if (_FlagOff32 != null) {
            return _FlagOff32!!
        }
        _FlagOff32 = ImageVector.Builder(
            name = "FlagOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(5f, 5.71f)
                verticalLineTo(28.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(21f)
                horizontalLineToRelative(14.3f)
                lineToRelative(8.85f, 8.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-27f, -27f)
                close()
                moveTo(19.3f, 20f)
                horizontalLineTo(6f)
                verticalLineTo(6.7f)
                lineTo(19.3f, 20f)
                close()
                moveToRelative(9.21f, 1f)
                horizontalLineToRelative(-5.73f)
                lineToRelative(-1f, -1f)
                horizontalLineToRelative(5.72f)
                lineToRelative(-5.89f, -7.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.6f)
                lineTo(27.5f, 4f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.45f, 0.28f)
                lineToRelative(-0.72f, -0.72f)
                curveTo(5.6f, 3.22f, 6.03f, 3f, 6.5f, 3f)
                horizontalLineToRelative(22f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.4f, 0.8f)
                lineTo(22.63f, 12f)
                lineToRelative(6.27f, 8.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, 0.8f)
                close()
            }
        }.build()
        return _FlagOff32!!
    }

@Suppress("ObjectPropertyName")
private var _FlagOff32: ImageVector? = null
