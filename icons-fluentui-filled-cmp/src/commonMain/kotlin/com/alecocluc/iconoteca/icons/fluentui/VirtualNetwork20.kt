package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VirtualNetwork20: ImageVector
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
                moveTo(4.7f, 6.16f)
                curveToRelative(0.34f, 0.25f, 0.4f, 0.72f, 0.14f, 1.05f)
                lineTo(2.7f, 10f)
                lineToRelative(2.14f, 2.8f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.18f, 0.9f)
                lineToRelative(-2.5f, -3.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -0.92f)
                lineToRelative(2.5f, -3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.05f, -0.13f)
                close()
                moveToRelative(10.46f, 6.63f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.18f, 0.92f)
                lineToRelative(2.5f, -3.25f)
                curveToRelative(0.21f, -0.27f, 0.21f, -0.65f, 0f, -0.92f)
                lineToRelative(-2.5f, -3.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.18f, 0.92f)
                lineTo(17.3f, 10f)
                lineToRelative(-2.14f, 2.8f)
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
