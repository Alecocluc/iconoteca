package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageCircle16: ImageVector
    get() {
        if (_ImageCircle16 != null) {
            return _ImageCircle16!!
        }
        _ImageCircle16 = ImageVector.Builder(
            name = "ImageCircle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 3f)
                arcToRelative(5f, 5f, 0f, false, false, -3.86f, 8.18f)
                lineToRelative(2.8f, -2.76f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.11f, 0f)
                lineToRelative(2.8f, 2.76f)
                arcTo(5f, 5f, 0f, false, false, 8f, 3f)
                close()
                moveToRelative(0f, 10f)
                curveToRelative(1.2f, 0f, 2.29f, -0.42f, 3.15f, -1.12f)
                lineToRelative(-2.8f, -2.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-2.8f, 2.75f)
                curveTo(5.71f, 12.58f, 6.81f, 13f, 8f, 13f)
                close()
                moveTo(2f, 8f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                arcTo(6f, 6f, 0f, false, true, 2f, 8f)
                close()
                moveToRelative(8f, -1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _ImageCircle16!!
    }

@Suppress("ObjectPropertyName")
private var _ImageCircle16: ImageVector? = null
