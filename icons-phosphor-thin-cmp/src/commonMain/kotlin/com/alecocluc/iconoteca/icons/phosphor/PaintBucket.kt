package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PaintBucket: ImageVector
    get() {
        if (_PaintBucket != null) {
            return _PaintBucket!!
        }
        _PaintBucket = ImageVector.Builder(
            name = "PaintBucket",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230.5f, 164.88f)
                arcToRelative(4f, 4f, 0f, false, false, -5f, 0f)
                curveToRelative(-0.88f, 0.7f, -21.5f, 17.45f, -21.5f, 39.12f)
                arcToRelative(24f, 24f, 0f, false, false, 48f, 0f)
                curveTo(252f, 182.33f, 231.38f, 165.58f, 230.5f, 164.88f)
                close()
                moveTo(228f, 220f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                curveToRelative(0f, -13.75f, 10.95f, -25.8f, 16f, -30.63f)
                curveToRelative(5.05f, 4.83f, 16f, 16.88f, 16f, 30.63f)
                arcTo(16f, 16f, 0f, false, true, 228f, 220f)
                close()
                moveToRelative(-1.17f, -99.34f)
                lineTo(119.34f, 13.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.65f, 0f)
                lineTo(70.25f, 56.6f)
                lineTo(42.82f, 29.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.65f, 5.66f)
                lineTo(64.6f, 62.26f)
                lineTo(17.86f, 109f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, 28.29f)
                lineToRelative(84.85f, 84.85f)
                arcToRelative(20f, 20f, 0f, false, false, 28.29f, 0f)
                lineToRelative(95.83f, -95.83f)
                arcTo(4f, 4f, 0f, false, false, 226.83f, 120.66f)
                close()
                moveTo(125.34f, 216.48f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineTo(23.51f, 131.63f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -17f)
                lineTo(70.25f, 67.92f)
                lineToRelative(34.2f, 34.2f)
                arcTo(24f, 24f, 0f, false, false, 141f, 133f)
                horizontalLineToRelative(0f)
                arcToRelative(24f, 24f, 0f, false, false, -30.86f, -36.51f)
                lineToRelative(-34.2f, -34.2f)
                lineToRelative(40.61f, -40.6f)
                lineTo(218.34f, 123.48f)
                close()
                moveToRelative(10f, -89.17f)
                arcToRelative(16f, 16f, 0f, true, true, 0f, -22.62f)
                arcTo(16f, 16f, 0f, false, true, 135.31f, 127.31f)
                close()
            }
        }.build()
        return _PaintBucket!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBucket: ImageVector? = null
