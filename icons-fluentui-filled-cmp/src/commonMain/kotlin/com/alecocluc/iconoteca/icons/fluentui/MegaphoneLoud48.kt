package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MegaphoneLoud48: ImageVector
    get() {
        if (_MegaphoneLoud48 != null) {
            return _MegaphoneLoud48!!
        }
        _MegaphoneLoud48 = ImageVector.Builder(
            name = "MegaphoneLoud48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.62f, 8.44f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 6.7f, -0.81f)
                lineToRelative(14.6f, 14.96f)
                lineToRelative(0.19f, 0.2f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -1.2f, 6.5f)
                lineToRelative(-0.24f, 0.13f)
                lineToRelative(-7.2f, 3.31f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -13.6f, 6.28f)
                lineToRelative(-3.46f, 1.6f)
                curveToRelative(-1.5f, 0.7f, -3.27f, 0.44f, -4.52f, -0.62f)
                lineToRelative(-0.25f, -0.22f)
                lineToRelative(-2.37f, -2.35f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -0.8f, -4.93f)
                lineToRelative(12.02f, -23.8f)
                lineToRelative(0.13f, -0.25f)
                close()
                moveToRelative(1.53f, 29.52f)
                arcToRelative(5f, 5f, 0f, false, false, 9.05f, -4.18f)
                lineToRelative(-9.05f, 4.18f)
                close()
                moveTo(45.25f, 15f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.5f)
                horizontalLineToRelative(-5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(-4.38f, -9.63f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 1.76f)
                lineToRelative(-4.5f, 4.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -1.76f, -1.76f)
                lineToRelative(4.5f, -4.5f)
                close()
                moveTo(31.6f, 2.74f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.36f, 0.78f)
                lineToRelative(-0.03f, 0.13f)
                lineToRelative(-1.5f, 4.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.38f, -0.8f)
                lineToRelative(1.5f, -4.5f)
                lineToRelative(0.05f, -0.11f)
                close()
            }
        }.build()
        return _MegaphoneLoud48!!
    }

@Suppress("ObjectPropertyName")
private var _MegaphoneLoud48: ImageVector? = null
