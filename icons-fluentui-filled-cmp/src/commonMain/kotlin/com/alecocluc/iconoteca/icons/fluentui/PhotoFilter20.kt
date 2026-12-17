package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PhotoFilter20: ImageVector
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
                moveTo(6.26f, 13.74f)
                arcToRelative(6f, 6f, 0f, true, true, 7.48f, -7.48f)
                arcToRelative(6f, 6f, 0f, true, true, -7.48f, 7.48f)
                close()
                moveTo(3.5f, 8f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6f, 12.03f)
                verticalLineTo(12f)
                arcToRelative(6f, 6f, 0f, false, true, 6.03f, -6f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3.5f, 8f)
                close()
                moveToRelative(4.47f, 6f)
                arcTo(4.5f, 4.5f, 0f, true, false, 14f, 7.97f)
                verticalLineTo(8f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineToRelative(-0.03f)
                close()
            }
        }.build()
        return _PhotoFilter20!!
    }

@Suppress("ObjectPropertyName")
private var _PhotoFilter20: ImageVector? = null
