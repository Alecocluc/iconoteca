package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoShort20: ImageVector
    get() {
        if (_VideoShort20 != null) {
            return _VideoShort20!!
        }
        _VideoShort20 = ImageVector.Builder(
            name = "VideoShort20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.15f, 2f)
                arcTo(3f, 3f, 0f, false, true, 16f, 5f)
                verticalLineToRelative(10f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(6.15f)
                close()
                moveTo(9.51f, 7.64f)
                arcTo(1f, 1f, 0f, false, false, 8f, 8.5f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.51f, 0.86f)
                lineToRelative(2.5f, -1.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.72f)
                lineToRelative(-2.5f, -1.5f)
                close()
            }
        }.build()
        return _VideoShort20!!
    }

@Suppress("ObjectPropertyName")
private var _VideoShort20: ImageVector? = null
