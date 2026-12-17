package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VirtualNetwork16: ImageVector
    get() {
        if (_VirtualNetwork16 != null) {
            return _VirtualNetwork16!!
        }
        _VirtualNetwork16 = ImageVector.Builder(
            name = "VirtualNetwork16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.12f, 4.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.76f, 0.64f)
                lineTo(1.65f, 8f)
                lineToRelative(2.23f, 2.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.76f, 0.64f)
                lineToRelative(-2.5f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.64f)
                lineToRelative(2.5f, -3f)
                close()
                moveToRelative(9.06f, -0.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.06f)
                lineToRelative(2.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.64f)
                lineToRelative(-2.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.76f, -0.64f)
                lineTo(14.35f, 8f)
                lineToRelative(-2.23f, -2.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.06f, -0.7f)
                close()
                moveToRelative(-1.05f, 2.51f)
                arcToRelative(0.88f, 0.88f, 0f, true, true, 0f, 1.75f)
                arcToRelative(0.88f, 0.88f, 0f, false, true, 0f, -1.75f)
                close()
                moveToRelative(-6.25f, 0f)
                arcToRelative(0.88f, 0.88f, 0f, true, true, 0f, 1.75f)
                arcToRelative(0.88f, 0.88f, 0f, false, true, 0f, -1.75f)
                close()
                moveToRelative(3.12f, 0f)
                arcToRelative(0.88f, 0.88f, 0f, true, true, 0f, 1.75f)
                arcToRelative(0.88f, 0.88f, 0f, false, true, 0f, -1.75f)
                close()
            }
        }.build()
        return _VirtualNetwork16!!
    }

@Suppress("ObjectPropertyName")
private var _VirtualNetwork16: ImageVector? = null
