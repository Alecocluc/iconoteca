package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VirtualNetwork24: ImageVector
    get() {
        if (_VirtualNetwork24 != null) {
            return _VirtualNetwork24!!
        }
        _VirtualNetwork24 = ImageVector.Builder(
            name = "VirtualNetwork24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.47f, 7.37f)
                arcToRelative(1f, 1f, 0f, false, true, 1.56f, 1.26f)
                lineTo(3.29f, 12f)
                lineToRelative(2.74f, 3.37f)
                arcToRelative(1f, 1f, 0f, false, true, -1.56f, 1.26f)
                lineToRelative(-3.25f, -4f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.26f)
                lineToRelative(3.25f, -4f)
                close()
                moveToRelative(13.65f, -0.15f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0.15f)
                lineToRelative(3.26f, 4f)
                curveToRelative(0.3f, 0.37f, 0.3f, 0.9f, 0f, 1.26f)
                lineToRelative(-3.25f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, -1.56f, -1.26f)
                lineTo(20.71f, 12f)
                lineToRelative(-2.74f, -3.37f)
                arcToRelative(1f, 1f, 0f, false, true, 0.15f, -1.4f)
                close()
                moveTo(7.5f, 10.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
                moveToRelative(4.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
                moveToRelative(4.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
            }
        }.build()
        return _VirtualNetwork24!!
    }

@Suppress("ObjectPropertyName")
private var _VirtualNetwork24: ImageVector? = null
