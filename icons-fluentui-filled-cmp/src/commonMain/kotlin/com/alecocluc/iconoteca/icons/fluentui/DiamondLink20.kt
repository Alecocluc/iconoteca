package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DiamondLink20: ImageVector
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
                moveTo(8.66f, 5.43f)
                arcToRelative(6.75f, 6.75f, 0f, false, true, 4f, 11.47f)
                horizontalLineToRelative(-0.01f)
                lineToRelative(-0.89f, 0.88f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -3.53f, 0f)
                lineToRelative(-6f, -6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -3.55f)
                lineToRelative(0.88f, -0.88f)
                curveToRelative(0.44f, -0.43f, 0.93f, -0.8f, 1.44f, -1.1f)
                curveToRelative(-0.14f, 0.65f, -0.2f, 1.31f, -0.17f, 1.96f)
                lineToRelative(-0.2f, 0.2f)
                lineToRelative(-0.9f, 0.89f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.41f)
                lineToRelative(6.01f, 6f)
                arcToRelative(1f, 1f, 0f, false, false, 1.41f, 0f)
                lineToRelative(0.89f, -0.88f)
                arcToRelative(5.25f, 5.25f, 0f, false, false, -3.6f, -8.95f)
                curveToRelative(0.13f, -0.51f, 0.35f, -1f, 0.67f, -1.45f)
                close()
                moveToRelative(-0.43f, -3.2f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.53f, 0f)
                lineToRelative(6f, 6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0.01f, 3.54f)
                lineToRelative(-0.88f, 0.88f)
                curveToRelative(-0.44f, 0.44f, -0.92f, 0.8f, -1.44f, 1.1f)
                curveToRelative(0.14f, -0.65f, 0.2f, -1.3f, 0.17f, -1.96f)
                lineToRelative(0.2f, -0.2f)
                lineToRelative(0.89f, -0.88f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.41f)
                lineToRelative(-6f, -6f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 0f)
                lineToRelative(-0.88f, 0.87f)
                arcToRelative(5.25f, 5.25f, 0f, false, false, 3.6f, 8.95f)
                curveToRelative(-0.13f, 0.52f, -0.35f, 1.01f, -0.67f, 1.46f)
                arcTo(6.75f, 6.75f, 0f, false, true, 7.35f, 3.11f)
                lineToRelative(0.88f, -0.87f)
                close()
            }
        }.build()
        return _DiamondLink20!!
    }

@Suppress("ObjectPropertyName")
private var _DiamondLink20: ImageVector? = null
