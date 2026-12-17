package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.HeartStraight: ImageVector
    get() {
        if (_HeartStraight != null) {
            return _HeartStraight!!
        }
        _HeartStraight = ImageVector.Builder(
            name = "HeartStraight",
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
                arcToRelative(58.07f, 58.07f, 0f, false, false, -81.92f, -0.1f)
                lineTo(128f, 69.05f)
                lineTo(114.91f, 56.86f)
                arcTo(58f, 58f, 0f, false, false, 33f, 139f)
                lineToRelative(89.35f, 90.66f)
                arcToRelative(8f, 8f, 0f, false, false, 11.4f, 0f)
                lineTo(223f, 139f)
                arcToRelative(58f, 58f, 0f, false, false, 0f, -82f)
                close()
                moveToRelative(-11.35f, 70.76f)
                lineTo(128f, 212.6f)
                lineTo(44.3f, 127.68f)
                arcToRelative(42f, 42f, 0f, false, true, 59.4f, -59.4f)
                lineToRelative(0.2f, 0.2f)
                lineToRelative(18.65f, 17.35f)
                arcToRelative(8f, 8f, 0f, false, false, 10.9f, 0f)
                lineTo(152.1f, 68.48f)
                lineToRelative(0.2f, -0.2f)
                arcToRelative(42f, 42f, 0f, true, true, 59.36f, 59.44f)
                close()
            }
        }.build()
        return _HeartStraight!!
    }

@Suppress("ObjectPropertyName")
private var _HeartStraight: ImageVector? = null
