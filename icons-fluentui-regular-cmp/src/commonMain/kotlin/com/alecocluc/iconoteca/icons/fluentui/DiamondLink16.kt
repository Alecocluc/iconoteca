package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DiamondLink16: ImageVector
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
                moveTo(6.82f, 4.28f)
                arcToRelative(5.54f, 5.54f, 0f, false, true, 3.31f, 9.42f)
                lineToRelative(-0.72f, 0.72f)
                arcToRelative(2f, 2f, 0f, false, true, -2.82f, 0f)
                lineToRelative(-5f, -5f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.83f)
                lineToRelative(0.71f, -0.72f)
                curveToRelative(0.33f, -0.32f, 0.68f, -0.6f, 1.05f, -0.82f)
                curveToRelative(-0.08f, 0.43f, -0.11f, 0.87f, -0.1f, 1.3f)
                lineTo(3f, 6.59f)
                lineToRelative(-0.72f, 0.71f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.42f)
                lineToRelative(5f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 0f)
                lineToRelative(0.71f, -0.72f)
                arcToRelative(4.54f, 4.54f, 0f, false, false, -3.04f, -7.74f)
                curveToRelative(0.1f, -0.34f, 0.24f, -0.66f, 0.44f, -0.97f)
                close()
                moveToRelative(-0.23f, -2.7f)
                arcToRelative(2f, 2f, 0f, false, true, 2.83f, 0f)
                lineToRelative(5f, 5f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 2.83f)
                lineToRelative(-0.72f, 0.72f)
                curveToRelative(-0.33f, 0.33f, -0.68f, 0.6f, -1.05f, 0.82f)
                curveToRelative(0.08f, -0.43f, 0.11f, -0.87f, 0.1f, -1.3f)
                lineToRelative(0.24f, -0.22f)
                lineToRelative(0.72f, -0.72f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                lineToRelative(-5f, -5f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 0f)
                lineToRelative(-0.72f, 0.72f)
                arcToRelative(4.54f, 4.54f, 0f, false, false, 3.05f, 7.74f)
                curveToRelative(-0.1f, 0.34f, -0.24f, 0.67f, -0.44f, 0.97f)
                arcTo(5.54f, 5.54f, 0f, false, true, 5.87f, 2.3f)
                lineToRelative(0.72f, -0.71f)
                close()
            }
        }.build()
        return _DiamondLink16!!
    }

@Suppress("ObjectPropertyName")
private var _DiamondLink16: ImageVector? = null
