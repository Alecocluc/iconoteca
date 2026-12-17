package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageCircle32: ImageVector
    get() {
        if (_ImageCircle32 != null) {
            return _ImageCircle32!!
        }
        _ImageCircle32 = ImageVector.Builder(
            name = "ImageCircle32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 4f)
                arcToRelative(12f, 12f, 0f, false, false, -9.22f, 19.69f)
                lineToRelative(7.45f, -7.46f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.54f, 0f)
                lineToRelative(7.44f, 7.46f)
                arcTo(12f, 12f, 0f, false, false, 16f, 4f)
                close()
                moveToRelative(7.81f, 21.11f)
                lineToRelative(-7.46f, -7.46f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(8.19f, 25.1f)
                arcToRelative(11.95f, 11.95f, 0f, false, false, 15.62f, 0f)
                close()
                moveTo(2f, 16f)
                arcToRelative(14f, 14f, 0f, true, true, 28f, 0f)
                arcToRelative(14f, 14f, 0f, false, true, -28f, 0f)
                close()
                moveToRelative(18.5f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, -7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, 7f)
                close()
            }
        }.build()
        return _ImageCircle32!!
    }

@Suppress("ObjectPropertyName")
private var _ImageCircle32: ImageVector? = null
