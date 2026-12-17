package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TreeEvergreen: ImageVector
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
                moveTo(227.16f, 189.54f)
                lineToRelative(-51f, -65.54f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, false, 3.17f, -6.44f)
                lineToRelative(-80f, -104f)
                arcToRelative(4f, 4f, 0f, false, false, -6.34f, 0f)
                lineToRelative(-80f, 104f)
                arcTo(4f, 4f, 0f, false, false, 48f, 124f)
                horizontalLineTo(79.82f)
                lineToRelative(-51f, 65.54f)
                arcTo(4f, 4f, 0f, false, false, 32f, 196f)
                horizontalLineToRelative(92f)
                verticalLineToRelative(44f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(196f)
                horizontalLineToRelative(92f)
                arcToRelative(4f, 4f, 0f, false, false, 3.16f, -6.46f)
                close()
                moveTo(40.18f, 188f)
                lineToRelative(51f, -65.54f)
                arcTo(4f, 4f, 0f, false, false, 88f, 116f)
                horizontalLineTo(56.12f)
                lineTo(128f, 22.56f)
                lineTo(199.88f, 116f)
                horizontalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, false, -3.16f, 6.46f)
                lineToRelative(51f, 65.54f)
                close()
            }
        }.build()
        return _TreeEvergreen!!
    }

@Suppress("ObjectPropertyName")
private var _TreeEvergreen: ImageVector? = null
