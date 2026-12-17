package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageCircle16: ImageVector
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
                moveTo(14f, 8f)
                curveToRelative(0f, 1.48f, -0.54f, 2.84f, -1.43f, 3.88f)
                lineTo(9.05f, 8.42f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.1f, 0f)
                lineToRelative(-3.52f, 3.46f)
                arcTo(6f, 6f, 0f, true, true, 14f, 8f)
                close()
                moveTo(8.35f, 9.13f)
                lineToRelative(3.51f, 3.46f)
                arcToRelative(5.98f, 5.98f, 0f, false, true, -7.72f, 0f)
                lineToRelative(3.5f, -3.46f)
                curveToRelative(0.2f, -0.19f, 0.52f, -0.19f, 0.71f, 0f)
                close()
                moveTo(10f, 7f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _ImageCircle16!!
    }

@Suppress("ObjectPropertyName")
private var _ImageCircle16: ImageVector? = null
