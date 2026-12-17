package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageCircle20: ImageVector
    get() {
        if (_ImageCircle20 != null) {
            return _ImageCircle20!!
        }
        _ImageCircle20 = ImageVector.Builder(
            name = "ImageCircle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 10f)
                curveToRelative(0f, 2.03f, -0.75f, 3.88f, -2f, 5.29f)
                lineToRelative(-4.95f, -4.87f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.1f, 0f)
                lineTo(4f, 15.29f)
                arcTo(8f, 8f, 0f, true, true, 18f, 10f)
                close()
                moveToRelative(-7.65f, 1.13f)
                lineTo(15.3f, 16f)
                arcToRelative(7.97f, 7.97f, 0f, false, true, -10.58f, 0f)
                lineToRelative(4.94f, -4.87f)
                curveToRelative(0.2f, -0.19f, 0.5f, -0.19f, 0.7f, 0f)
                close()
                moveToRelative(2.4f, -2.63f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
            }
        }.build()
        return _ImageCircle20!!
    }

@Suppress("ObjectPropertyName")
private var _ImageCircle20: ImageVector? = null
