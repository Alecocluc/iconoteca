package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageCircle28: ImageVector
    get() {
        if (_ImageCircle28 != null) {
            return _ImageCircle28!!
        }
        _ImageCircle28 = ImageVector.Builder(
            name = "ImageCircle28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3.5f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, 7.9f, 17.4f)
                lineToRelative(-6.5f, -6.34f)
                arcToRelative(2f, 2f, 0f, false, false, -2.8f, 0f)
                lineTo(6.1f, 20.9f)
                arcTo(10.5f, 10.5f, 0f, false, true, 14f, 3.5f)
                close()
                moveToRelative(8.58f, 18.9f)
                arcTo(12f, 12f, 0f, true, false, 5.43f, 5.6f)
                arcToRelative(12f, 12f, 0f, false, false, 17.15f, 16.78f)
                close()
                moveToRelative(-1.74f, -0.44f)
                arcToRelative(10.46f, 10.46f, 0f, false, true, -13.68f, 0f)
                lineToRelative(6.5f, -6.33f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.69f, 0f)
                lineToRelative(6.5f, 6.33f)
                close()
                moveTo(18f, 11f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
            }
        }.build()
        return _ImageCircle28!!
    }

@Suppress("ObjectPropertyName")
private var _ImageCircle28: ImageVector? = null
