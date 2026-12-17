package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.HeartStraightBreak: ImageVector
    get() {
        if (_HeartStraightBreak != null) {
            return _HeartStraightBreak!!
        }
        _HeartStraightBreak = ImageVector.Builder(
            name = "HeartStraightBreak",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(221.62f, 58.38f)
                arcToRelative(56.06f, 56.06f, 0f, false, false, -79.16f, 0f)
                lineTo(128f, 72.24f)
                lineToRelative(-14.44f, -13.9f)
                arcToRelative(56f, 56f, 0f, false, false, -79.2f, 79.21f)
                lineToRelative(89.37f, 90.66f)
                arcToRelative(6f, 6f, 0f, false, false, 8.55f, 0f)
                lineToRelative(89.33f, -90.63f)
                arcTo(56.06f, 56.06f, 0f, false, false, 221.62f, 58.38f)
                close()
                moveToRelative(-8.51f, 70.75f)
                lineTo(128f, 215.45f)
                lineTo(42.89f, 129.1f)
                arcToRelative(44f, 44f, 0f, false, true, 62.23f, -62.24f)
                lineToRelative(0.08f, 0.08f)
                lineToRelative(14.16f, 13.64f)
                lineTo(107.85f, 91.66f)
                arcToRelative(6f, 6f, 0f, false, false, -0.08f, 8.56f)
                lineTo(135.53f, 128f)
                lineToRelative(-11.76f, 11.76f)
                arcToRelative(6f, 6f, 0f, true, false, 8.49f, 8.48f)
                lineToRelative(16f, -16f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -8.49f)
                lineTo(120.58f, 96.06f)
                lineToRelative(30.24f, -29.12f)
                arcToRelative(0.3f, 0.3f, 0f, false, false, 0.08f, -0.08f)
                arcToRelative(44f, 44f, 0f, true, true, 62.21f, 62.27f)
                close()
            }
        }.build()
        return _HeartStraightBreak!!
    }

@Suppress("ObjectPropertyName")
private var _HeartStraightBreak: ImageVector? = null
