package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VirtualNetwork24: ImageVector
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
                moveTo(4.67f, 7.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.16f, 0.96f)
                lineTo(2.73f, 12f)
                lineToRelative(3.1f, 3.77f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.16f, 0.96f)
                lineToRelative(-3.5f, -4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -0.96f)
                lineToRelative(3.5f, -4.25f)
                close()
                moveToRelative(13.6f, -0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 0.1f)
                lineToRelative(3.5f, 4.25f)
                curveToRelative(0.23f, 0.28f, 0.23f, 0.68f, 0f, 0.96f)
                lineToRelative(-3.5f, 4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.16f, -0.96f)
                lineToRelative(3.1f, -3.77f)
                lineToRelative(-3.1f, -3.77f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, -1.06f)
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
