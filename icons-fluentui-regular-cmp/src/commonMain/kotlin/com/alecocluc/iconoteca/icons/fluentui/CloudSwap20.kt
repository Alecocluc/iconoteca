package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudSwap20: ImageVector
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
                moveTo(10f, 4f)
                curveToRelative(2.82f, 0f, 4.41f, 1.92f, 4.65f, 4.25f)
                horizontalLineToRelative(0.07f)
                arcTo(3.33f, 3.33f, 0f, false, true, 18f, 11.62f)
                curveToRelative(0f, 0.38f, -0.06f, 0.75f, -0.17f, 1.09f)
                lineToRelative(-0.84f, -0.84f)
                lineToRelative(0.01f, -0.25f)
                arcToRelative(2.33f, 2.33f, 0f, false, false, -2.28f, -2.37f)
                horizontalLineToRelative(-0.07f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -0.9f)
                curveTo(13.45f, 6.32f, 12.11f, 5f, 10f, 5f)
                reflectiveCurveTo(6.55f, 6.32f, 6.35f, 8.35f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 0.9f)
                horizontalLineToRelative(-0.07f)
                arcTo(2.33f, 2.33f, 0f, false, false, 3f, 11.62f)
                arcTo(2.33f, 2.33f, 0f, false, false, 5.28f, 14f)
                horizontalLineToRelative(2.8f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(-2.8f)
                arcTo(3.33f, 3.33f, 0f, false, true, 2f, 11.62f)
                curveToRelative(0f, -1.8f, 1.37f, -3.27f, 3.1f, -3.37f)
                horizontalLineToRelative(0.25f)
                curveTo(5.6f, 5.9f, 7.18f, 4f, 10f, 4f)
                close()
                moveToRelative(1.85f, 8.85f)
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
