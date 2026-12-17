package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LeafOne16: ImageVector
    get() {
        if (_LeafOne16 != null) {
            return _LeafOne16!!
        }
        _LeafOne16 = ImageVector.Builder(
            name = "LeafOne16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 13.02f)
                verticalLineToRelative(1.48f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-1.48f)
                arcToRelative(4.89f, 4.89f, 0f, false, false, 2.77f, -8.49f)
                lineToRelative(-2.43f, -2.2f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.68f, 0f)
                lineToRelative(-2.43f, 2.2f)
                arcToRelative(4.89f, 4.89f, 0f, false, false, 2.77f, 8.5f)
                close()
                moveToRelative(3.1f, -7.74f)
                arcToRelative(3.89f, 3.89f, 0f, false, true, -2.1f, 6.74f)
                verticalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(4.52f)
                arcToRelative(3.89f, 3.89f, 0f, false, true, -2.1f, -6.74f)
                lineToRelative(2.43f, -2.2f)
                curveToRelative(0.1f, -0.09f, 0.24f, -0.09f, 0.34f, 0f)
                lineToRelative(2.43f, 2.2f)
                close()
            }
        }.build()
        return _LeafOne16!!
    }

@Suppress("ObjectPropertyName")
private var _LeafOne16: ImageVector? = null
