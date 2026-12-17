package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VirtualNetwork16: ImageVector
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
                moveTo(2.92f, 4.78f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.16f, 0.94f)
                lineTo(2.22f, 8f)
                lineToRelative(1.86f, 2.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.16f, 0.95f)
                lineTo(0.67f, 8.48f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -0.95f)
                lineToRelative(2.25f, -2.75f)
                close()
                moveToRelative(9.1f, -0.11f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 0.1f)
                lineToRelative(2.25f, 2.76f)
                curveToRelative(0.23f, 0.27f, 0.23f, 0.67f, 0f, 0.95f)
                lineToRelative(-2.25f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.16f, -0.95f)
                lineTo(13.78f, 8f)
                lineToRelative(-1.86f, -2.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, -1.05f)
                close()
                moveToRelative(-0.9f, 2.46f)
                arcToRelative(0.88f, 0.88f, 0f, true, true, 0f, 1.75f)
                arcToRelative(0.88f, 0.88f, 0f, false, true, 0f, -1.75f)
                close()
                moveToRelative(-6.24f, 0f)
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
