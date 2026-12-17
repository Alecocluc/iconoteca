package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ImageCircle32: ImageVector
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
                moveTo(25.23f, 26.53f)
                arcTo(13.95f, 13.95f, 0f, false, true, 16f, 30f)
                curveToRelative(-3.54f, 0f, -6.76f, -1.31f, -9.23f, -3.47f)
                lineToRelative(8.88f, -8.88f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(8.88f, 8.88f)
                close()
                moveToRelative(1.4f, -1.42f)
                lineToRelative(-8.86f, -8.88f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3.54f, 0f)
                lineToRelative(-8.86f, 8.88f)
                arcToRelative(14f, 14f, 0f, true, true, 21.27f, 0f)
                close()
                moveTo(24f, 11.25f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, -6.5f, 0f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 6.5f, 0f)
                close()
            }
        }.build()
        return _ImageCircle32!!
    }

@Suppress("ObjectPropertyName")
private var _ImageCircle32: ImageVector? = null
