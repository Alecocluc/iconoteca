package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PhotoFilter20: ImageVector
    get() {
        if (_PhotoFilter20 != null) {
            return _PhotoFilter20!!
        }
        _PhotoFilter20 = ImageVector.Builder(
            name = "PhotoFilter20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 8f)
                arcToRelative(6f, 6f, 0f, false, false, 4.26f, 5.74f)
                arcToRelative(6f, 6f, 0f, true, false, 7.48f, -7.48f)
                arcTo(6f, 6f, 0f, false, false, 2f, 8f)
                close()
                moveToRelative(6f, -5f)
                arcToRelative(5f, 5f, 0f, false, true, 4.6f, 3.03f)
                lineTo(12f, 6f)
                arcToRelative(6f, 6f, 0f, false, false, -5.97f, 6.6f)
                arcTo(5f, 5f, 0f, false, true, 8f, 3f)
                close()
                moveToRelative(9f, 9f)
                arcToRelative(5f, 5f, 0f, false, true, -9.6f, 1.97f)
                lineTo(8f, 14f)
                arcToRelative(6f, 6f, 0f, false, false, 5.97f, -6.6f)
                arcTo(5f, 5f, 0f, false, true, 17f, 12f)
                close()
            }
        }.build()
        return _PhotoFilter20!!
    }

@Suppress("ObjectPropertyName")
private var _PhotoFilter20: ImageVector? = null
