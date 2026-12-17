package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.HeartStraightBreak: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(217.36f, 133.36f)
                lineTo(128f, 224f)
                lineTo(38.64f, 133.36f)
                arcToRelative(50f, 50f, 0f, false, true, 70.72f, -70.72f)
                lineTo(128f, 80f)
                lineToRelative(18.64f, -17.36f)
                arcToRelative(50f, 50f, 0f, true, true, 70.72f, 70.72f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(223f, 57f)
                arcToRelative(58.1f, 58.1f, 0f, false, false, -82f, -0.06f)
                lineTo(128f, 69.47f)
                lineTo(115f, 56.91f)
                arcToRelative(58f, 58f, 0f, false, false, -82f, 82.05f)
                lineToRelative(89.37f, 90.66f)
                arcToRelative(8f, 8f, 0f, false, false, 11.4f, 0f)
                lineTo(223f, 139f)
                arcTo(58.09f, 58.09f, 0f, false, false, 223f, 57f)
                close()
                moveToRelative(-11.36f, 70.76f)
                lineTo(128f, 212.6f)
                lineTo(44.29f, 127.68f)
                arcToRelative(42f, 42f, 0f, true, true, 59.41f, -59.4f)
                lineToRelative(0.1f, 0.1f)
                lineToRelative(12.67f, 12.19f)
                lineToRelative(-10f, 9.65f)
                arcToRelative(8f, 8f, 0f, false, false, -0.11f, 11.42f)
                lineTo(132.69f, 128f)
                lineToRelative(-10.35f, 10.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineToRelative(16f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -11.31f)
                lineTo(123.42f, 96.09f)
                lineTo(152.2f, 68.38f)
                lineToRelative(0.11f, -0.1f)
                arcToRelative(42f, 42f, 0f, true, true, 59.37f, 59.44f)
                close()
            }
        }.build()
        return _HeartStraightBreak!!
    }

@Suppress("ObjectPropertyName")
private var _HeartStraightBreak: ImageVector? = null
