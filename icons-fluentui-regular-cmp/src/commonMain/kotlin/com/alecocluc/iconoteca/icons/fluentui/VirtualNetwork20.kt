package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VirtualNetwork20: ImageVector
    get() {
        if (_VirtualNetwork20 != null) {
            return _VirtualNetwork20!!
        }
        _VirtualNetwork20 = ImageVector.Builder(
            name = "VirtualNetwork20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.83f, 6.12f)
                curveToRelative(0.2f, 0.18f, 0.23f, 0.5f, 0.05f, 0.7f)
                lineTo(2.16f, 10f)
                lineToRelative(2.72f, 3.17f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.76f, 0.66f)
                lineToRelative(-3f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.66f)
                lineToRelative(3f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.05f)
                close()
                moveToRelative(10.29f, 7.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.76f, 0.66f)
                lineToRelative(3f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.66f)
                lineToRelative(-3f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.76f, 0.66f)
                lineTo(17.84f, 10f)
                lineToRelative(-2.72f, 3.17f)
                close()
                moveTo(6f, 11f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(5f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(3f, 1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _VirtualNetwork20!!
    }

@Suppress("ObjectPropertyName")
private var _VirtualNetwork20: ImageVector? = null
