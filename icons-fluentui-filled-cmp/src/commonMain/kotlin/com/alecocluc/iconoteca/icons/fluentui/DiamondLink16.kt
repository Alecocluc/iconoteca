package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DiamondLink16: ImageVector
    get() {
        if (_DiamondLink16 != null) {
            return _DiamondLink16!!
        }
        _DiamondLink16 = ImageVector.Builder(
            name = "DiamondLink16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.38f, 4.36f)
                arcToRelative(5.54f, 5.54f, 0f, false, true, 2.96f, 9.12f)
                lineToRelative(-0.2f, 0.2f)
                lineToRelative(-0.72f, 0.74f)
                arcToRelative(2f, 2f, 0f, false, true, -2.83f, 0f)
                lineToRelative(-5f, -5f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.83f)
                lineToRelative(0.73f, -0.73f)
                curveToRelative(0.31f, -0.32f, 0.66f, -0.59f, 1.03f, -0.81f)
                arcTo(6.57f, 6.57f, 0f, false, false, 3.29f, 7f)
                lineToRelative(-0.64f, 0.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(5f, 5f)
                curveToRelative(0.2f, 0.2f, 0.51f, 0.2f, 0.7f, 0f)
                lineToRelative(0.74f, -0.72f)
                lineToRelative(0.14f, -0.16f)
                arcToRelative(4.04f, 4.04f, 0f, false, false, -2.45f, -6.7f)
                curveToRelative(0.07f, -0.5f, 0.27f, -0.99f, 0.6f, -1.41f)
                close()
                moveTo(6.6f, 1.59f)
                arcToRelative(2f, 2f, 0f, false, true, 2.83f, 0f)
                lineToRelative(5f, 5f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 2.82f)
                lineToRelative(-0.73f, 0.73f)
                curveToRelative(-0.32f, 0.32f, -0.67f, 0.59f, -1.03f, 0.81f)
                curveToRelative(0.12f, -0.64f, 0.13f, -1.3f, 0.06f, -1.96f)
                lineToRelative(0.64f, -0.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-5f, -5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-0.74f, 0.73f)
                arcToRelative(4.03f, 4.03f, 0f, false, false, 2.3f, 6.85f)
                curveToRelative(-0.07f, 0.5f, -0.27f, 1f, -0.6f, 1.41f)
                arcToRelative(5.54f, 5.54f, 0f, false, true, -2.76f, -9.33f)
                lineToRelative(0.73f, -0.72f)
                close()
            }
        }.build()
        return _DiamondLink16!!
    }

@Suppress("ObjectPropertyName")
private var _DiamondLink16: ImageVector? = null
