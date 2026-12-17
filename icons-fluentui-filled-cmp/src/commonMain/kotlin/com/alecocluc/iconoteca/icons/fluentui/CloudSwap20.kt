package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CloudSwap20: ImageVector
    get() {
        if (_CloudSwap20 != null) {
            return _CloudSwap20!!
        }
        _CloudSwap20 = ImageVector.Builder(
            name = "CloudSwap20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.65f, 8.25f)
                curveTo(14.4f, 5.92f, 12.82f, 4f, 10f, 4f)
                curveTo(7.18f, 4f, 5.59f, 5.9f, 5.35f, 8.25f)
                horizontalLineTo(5.1f)
                arcTo(3.34f, 3.34f, 0f, false, false, 2f, 11.62f)
                arcTo(3.33f, 3.33f, 0f, false, false, 5.28f, 15f)
                horizontalLineToRelative(2.8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.36f, -1.56f)
                lineToRelative(2f, -2f)
                arcTo(1.5f, 1.5f, 0f, false, true, 12.9f, 13f)
                horizontalLineToRelative(1.18f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.47f, -1.56f)
                lineToRelative(1.27f, 1.27f)
                curveToRelative(0.1f, -0.34f, 0.17f, -0.7f, 0.17f, -1.09f)
                arcToRelative(3.33f, 3.33f, 0f, false, false, -3.28f, -3.37f)
                horizontalLineToRelative(-0.07f)
                close()
                moveToRelative(-2.8f, 4.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(10.71f, 15f)
                horizontalLineToRelative(5.58f)
                lineToRelative(-1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(16.29f, 14f)
                horizontalLineToRelative(-5.58f)
                lineToRelative(1.14f, -1.15f)
                close()
            }
        }.build()
        return _CloudSwap20!!
    }

@Suppress("ObjectPropertyName")
private var _CloudSwap20: ImageVector? = null
