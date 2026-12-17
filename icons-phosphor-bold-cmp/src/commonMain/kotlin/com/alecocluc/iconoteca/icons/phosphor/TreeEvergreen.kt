package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TreeEvergreen: ImageVector
    get() {
        if (_TreeEvergreen != null) {
            return _TreeEvergreen!!
        }
        _TreeEvergreen = ImageVector.Builder(
            name = "TreeEvergreen",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(233.47f, 184.63f)
                lineTo(192.54f, 132f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 9.51f, -19.32f)
                lineToRelative(-80f, -104f)
                arcToRelative(12f, 12f, 0f, false, false, -19f, 0f)
                lineToRelative(-80f, 104f)
                arcTo(12f, 12f, 0f, false, false, 48f, 132f)
                horizontalLineTo(63.46f)
                lineTo(22.53f, 184.63f)
                arcTo(12f, 12f, 0f, false, false, 32f, 204f)
                horizontalLineToRelative(84f)
                verticalLineToRelative(36f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(204f)
                horizontalLineToRelative(84f)
                arcToRelative(12f, 12f, 0f, false, false, 9.47f, -19.37f)
                close()
                moveTo(56.54f, 180f)
                lineToRelative(40.93f, -52.63f)
                arcTo(12f, 12f, 0f, false, false, 88f, 108f)
                horizontalLineTo(72.37f)
                lineTo(128f, 35.68f)
                lineTo(183.63f, 108f)
                horizontalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, false, -9.47f, 19.37f)
                lineTo(199.46f, 180f)
                close()
            }
        }.build()
        return _TreeEvergreen!!
    }

@Suppress("ObjectPropertyName")
private var _TreeEvergreen: ImageVector? = null
