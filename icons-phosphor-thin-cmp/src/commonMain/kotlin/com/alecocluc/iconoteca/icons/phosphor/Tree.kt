package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Tree: ImageVector
    get() {
        if (_Tree != null) {
            return _Tree!!
        }
        _Tree = ImageVector.Builder(
            name = "Tree",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(196.42f, 66.23f)
                arcToRelative(4f, 4f, 0f, false, true, -2f, -2.09f)
                arcToRelative(72f, 72f, 0f, false, false, -132.82f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -2f, 2.09f)
                arcTo(68.23f, 68.23f, 0f, false, false, 20f, 127.81f)
                curveToRelative(-0.1f, 36.66f, 29.62f, 67.24f, 66.25f, 68.17f)
                arcTo(67.74f, 67.74f, 0f, false, false, 124f, 185.67f)
                verticalLineTo(232f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(185.67f)
                arcTo(67.47f, 67.47f, 0f, false, false, 168f, 196f)
                lineToRelative(1.76f, 0f)
                curveToRelative(36.62f, -0.93f, 66.34f, -31.51f, 66.24f, -68.17f)
                arcTo(68.23f, 68.23f, 0f, false, false, 196.42f, 66.23f)
                close()
                moveTo(169.55f, 188f)
                arcTo(59.43f, 59.43f, 0f, false, true, 134.7f, 177.9f)
                arcToRelative(12.39f, 12.39f, 0f, false, false, -2.7f, -1.35f)
                verticalLineTo(130.47f)
                lineToRelative(45.79f, -22.89f)
                arcToRelative(4f, 4f, 0f, true, false, -3.58f, -7.16f)
                lineTo(132f, 121.53f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(57.53f)
                lineTo(81.79f, 124.42f)
                arcToRelative(4f, 4f, 0f, true, false, -3.58f, 7.16f)
                lineTo(124f, 154.47f)
                verticalLineToRelative(22.08f)
                arcToRelative(12.39f, 12.39f, 0f, false, false, -2.7f, 1.35f)
                arcTo(59.36f, 59.36f, 0f, false, true, 86.45f, 188f)
                arcTo(60f, 60f, 0f, false, true, 62.93f, 73.49f)
                arcToRelative(11.92f, 11.92f, 0f, false, false, 6f, -6.25f)
                arcToRelative(64f, 64f, 0f, false, true, 118.08f, 0f)
                arcToRelative(11.92f, 11.92f, 0f, false, false, 6f, 6.25f)
                arcTo(60f, 60f, 0f, false, true, 169.55f, 188f)
                close()
            }
        }.build()
        return _Tree!!
    }

@Suppress("ObjectPropertyName")
private var _Tree: ImageVector? = null
