package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageCircle20: ImageVector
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
                moveTo(10f, 3f)
                arcToRelative(7f, 7f, 0f, false, false, -5.29f, 11.59f)
                lineToRelative(4.24f, -4.17f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.1f, 0f)
                lineToRelative(4.24f, 4.17f)
                arcTo(7f, 7f, 0f, false, false, 10f, 3f)
                close()
                moveToRelative(0f, 14f)
                curveToRelative(1.75f, 0f, 3.35f, -0.64f, 4.58f, -1.7f)
                lineToRelative(-4.23f, -4.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(5.42f, 15.3f)
                arcTo(6.97f, 6.97f, 0f, false, false, 10f, 17f)
                close()
                moveToRelative(-8f, -7f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(11f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                close()
                moveToRelative(1f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
            }
        }.build()
        return _ImageCircle20!!
    }

@Suppress("ObjectPropertyName")
private var _ImageCircle20: ImageVector? = null
