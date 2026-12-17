package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CubeCheckmark16: ImageVector
    get() {
        if (_CubeCheckmark16 != null) {
            return _CubeCheckmark16!!
        }
        _CubeCheckmark16 = ImageVector.Builder(
            name = "CubeCheckmark16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.7f, 5.04f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.4f, 0.92f)
                lineToRelative(3.2f, 1.37f)
                verticalLineToRelative(0.4f)
                arcTo(5.48f, 5.48f, 0f, false, true, 11.6f, 6f)
                lineToRelative(0.1f, -0.04f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.4f, -0.92f)
                lineTo(8f, 6.46f)
                lineTo(4.7f, 5.04f)
                close()
                moveToRelative(-2.38f, 6.74f)
                lineToRelative(3.99f, 1.53f)
                curveToRelative(0.16f, 0.48f, 0.4f, 0.93f, 0.68f, 1.34f)
                arcToRelative(2.6f, 2.6f, 0f, false, true, -0.07f, -0.03f)
                lineToRelative(-4.96f, -1.9f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.96f, -1.4f)
                verticalLineTo(4.68f)
                curveToRelative(0f, -0.62f, 0.38f, -1.18f, 0.96f, -1.4f)
                lineToRelative(4.96f, -1.91f)
                arcToRelative(3f, 3f, 0f, false, true, 2.16f, 0f)
                lineToRelative(4.96f, 1.9f)
                curveToRelative(0.58f, 0.23f, 0.96f, 0.79f, 0.96f, 1.4f)
                verticalLineToRelative(2.58f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1f, -0.66f)
                verticalLineTo(4.69f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.32f, -0.47f)
                lineToRelative(-4.96f, -1.9f)
                arcToRelative(2f, 2f, 0f, false, false, -1.44f, 0f)
                lineToRelative(-4.96f, 1.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.32f, 0.47f)
                verticalLineToRelative(6.62f)
                curveToRelative(0f, 0.21f, 0.13f, 0.4f, 0.32f, 0.47f)
                close()
                moveTo(16f, 11.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-5.15f, 1.85f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2.65f, 2.64f)
                lineToRelative(-0.65f, -0.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1f, 1f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _CubeCheckmark16!!
    }

@Suppress("ObjectPropertyName")
private var _CubeCheckmark16: ImageVector? = null
