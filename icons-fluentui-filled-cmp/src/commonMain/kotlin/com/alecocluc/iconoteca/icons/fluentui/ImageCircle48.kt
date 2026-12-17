package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageCircle48: ImageVector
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
                moveTo(37.1f, 39.12f)
                arcTo(19.92f, 19.92f, 0f, false, true, 24f, 44f)
                curveToRelative(-5f, 0f, -9.59f, -1.84f, -13.1f, -4.88f)
                lineToRelative(12.4f, -12.33f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(12.4f, 12.33f)
                close()
                moveToRelative(1.78f, -1.76f)
                lineTo(26.47f, 25.02f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -4.94f, 0f)
                lineTo(9.12f, 37.36f)
                arcToRelative(20f, 20f, 0f, true, true, 29.76f, 0f)
                close()
                moveTo(35f, 17f)
                arcToRelative(4f, 4f, 0f, true, false, -8f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                close()
            }
        }.build()
        return _ImageCircle48!!
    }

@Suppress("ObjectPropertyName")
private var _ImageCircle48: ImageVector? = null
