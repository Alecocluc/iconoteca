package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DiamondLink20: ImageVector
    get() {
        if (_DiamondLink20 != null) {
            return _DiamondLink20!!
        }
        _DiamondLink20 = ImageVector.Builder(
            name = "DiamondLink20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.07f, 5.47f)
                arcToRelative(6.75f, 6.75f, 0f, false, true, 4.5f, 11.5f)
                lineToRelative(-0.8f, 0.8f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -3.54f, 0f)
                lineToRelative(-6f, -6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -3.54f)
                lineToRelative(0.8f, -0.8f)
                arcToRelative(6.75f, 6.75f, 0f, false, true, 1.59f, -1.17f)
                curveToRelative(-0.09f, 0.41f, -0.14f, 0.84f, -0.15f, 1.26f)
                curveToRelative(-0.26f, 0.19f, -0.5f, 0.4f, -0.74f, 0.63f)
                lineToRelative(-0.8f, 0.79f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.12f)
                lineToRelative(6.01f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, 0f)
                lineToRelative(0.8f, -0.79f)
                lineToRelative(0.2f, -0.21f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, -4.4f, -9.6f)
                curveToRelative(0.1f, -0.34f, 0.23f, -0.67f, 0.4f, -0.99f)
                close()
                moveToRelative(0.16f, -3.24f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.54f, 0f)
                lineToRelative(6f, 6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 3.54f)
                lineToRelative(-0.8f, 0.8f)
                curveToRelative(-0.47f, 0.47f, -1.01f, 0.87f, -1.59f, 1.17f)
                curveToRelative(0.09f, -0.41f, 0.14f, -0.84f, 0.15f, -1.26f)
                curveToRelative(0.26f, -0.19f, 0.5f, -0.4f, 0.74f, -0.63f)
                lineToRelative(0.8f, -0.79f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.12f)
                lineToRelative(-6.01f, -6f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, 0f)
                lineToRelative(-0.8f, 0.79f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, 4.21f, 9.8f)
                curveToRelative(-0.1f, 0.35f, -0.24f, 0.68f, -0.42f, 1f)
                arcToRelative(6.75f, 6.75f, 0f, false, true, -4.5f, -11.5f)
                lineToRelative(0.8f, -0.8f)
                close()
            }
        }.build()
        return _DiamondLink20!!
    }

@Suppress("ObjectPropertyName")
private var _DiamondLink20: ImageVector? = null
