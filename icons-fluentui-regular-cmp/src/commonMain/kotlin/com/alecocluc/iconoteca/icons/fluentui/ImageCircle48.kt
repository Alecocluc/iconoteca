package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageCircle48: ImageVector
    get() {
        if (_ImageCircle48 != null) {
            return _ImageCircle48!!
        }
        _ImageCircle48 = ImageVector.Builder(
            name = "ImageCircle48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 6.5f)
                arcToRelative(17.5f, 17.5f, 0f, false, false, -13.1f, 29.1f)
                lineToRelative(10.63f, -10.58f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 4.94f, 0f)
                lineTo(37.1f, 35.6f)
                arcTo(17.5f, 17.5f, 0f, false, false, 24f, 6.5f)
                close()
                moveToRelative(11.32f, 30.85f)
                lineTo(24.7f, 26.79f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 0f)
                lineTo(12.7f, 37.35f)
                curveToRelative(3.04f, 2.59f, 7f, 4.15f, 11.31f, 4.15f)
                curveToRelative(4.32f, 0f, 8.27f, -1.56f, 11.32f, -4.15f)
                close()
                moveTo(4f, 24f)
                arcToRelative(20f, 20f, 0f, true, true, 40f, 0f)
                arcToRelative(20f, 20f, 0f, false, true, -40f, 0f)
                close()
                moveToRelative(26.5f, -4.5f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 4f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
            }
        }.build()
        return _ImageCircle48!!
    }

@Suppress("ObjectPropertyName")
private var _ImageCircle48: ImageVector? = null
