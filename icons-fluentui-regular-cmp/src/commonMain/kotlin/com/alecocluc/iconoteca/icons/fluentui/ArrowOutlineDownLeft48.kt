package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowOutlineDownLeft48: ImageVector
    get() {
        if (_ArrowOutlineDownLeft48 != null) {
            return _ArrowOutlineDownLeft48!!
        }
        _ArrowOutlineDownLeft48 = ImageVector.Builder(
            name = "ArrowOutlineDownLeft48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.86f, 43.97f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, -5.82f, -5.81f)
                lineToRelative(2.66f, -23.4f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 7.2f, -2.54f)
                lineTo(16.74f, 15f)
                lineToRelative(9.47f, -9.46f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, 7.43f, 0f)
                lineToRelative(8.83f, 8.85f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, 0f, 7.43f)
                lineTo(33f, 31.27f)
                lineToRelative(2.75f, 2.75f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -2.51f, 7.22f)
                lineTo(9.86f, 43.97f)
                close()
                moveToRelative(-3.34f, -5.53f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 3.05f, 3.04f)
                lineToRelative(23.39f, -2.72f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 1.03f, -2.97f)
                lineToRelative(-3.63f, -3.64f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -1.77f)
                lineTo(40.7f, 20.05f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 0f, -3.89f)
                lineToRelative(-8.83f, -8.85f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -3.9f, 0f)
                lineTo(17.65f, 17.65f)
                curveToRelative(-0.49f, 0.48f, -1.27f, 0.48f, -1.76f, 0f)
                lineTo(12.15f, 14f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.96f, 1.05f)
                lineTo(6.52f, 38.44f)
                close()
            }
        }.build()
        return _ArrowOutlineDownLeft48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowOutlineDownLeft48: ImageVector? = null
