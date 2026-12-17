package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CubeCheckmark20: ImageVector
    get() {
        if (_CubeCheckmark20 != null) {
            return _CubeCheckmark20!!
        }
        _CubeCheckmark20 = ImageVector.Builder(
            name = "CubeCheckmark20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.7f, 6.04f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.4f, 0.92f)
                lineToRelative(4.2f, 1.87f)
                verticalLineToRelative(3.38f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 1f, -1.48f)
                verticalLineToRelative(-1.9f)
                lineToRelative(4.2f, -1.87f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.4f, -0.92f)
                lineTo(10f, 7.95f)
                lineToRelative(-4.3f, -1.9f)
                close()
                moveTo(9.07f, 16.6f)
                curveToRelative(0.13f, 0.05f, 0.26f, 0.1f, 0.4f, 0.12f)
                curveToRelative(0.16f, 0.38f, 0.36f, 0.73f, 0.6f, 1.06f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -1.37f, -0.25f)
                lineToRelative(-5.76f, -2.3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.94f, -1.4f)
                verticalLineTo(6.18f)
                curveToRelative(0f, -0.62f, 0.37f, -1.17f, 0.94f, -1.4f)
                lineToRelative(5.76f, -2.3f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 2.6f, 0f)
                lineToRelative(5.76f, 2.3f)
                curveToRelative(0.57f, 0.23f, 0.94f, 0.78f, 0.94f, 1.4f)
                verticalLineToRelative(4.08f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1f, -0.66f)
                verticalLineTo(6.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.31f, -0.47f)
                lineToRelative(-5.76f, -2.3f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.86f, 0f)
                lineToRelative(-5.76f, 2.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.31f, 0.47f)
                verticalLineToRelative(7.64f)
                curveToRelative(0f, 0.2f, 0.12f, 0.4f, 0.31f, 0.47f)
                lineToRelative(5.76f, 2.3f)
                close()
                moveTo(19f, 14.5f)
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
        return _CubeCheckmark20!!
    }

@Suppress("ObjectPropertyName")
private var _CubeCheckmark20: ImageVector? = null
