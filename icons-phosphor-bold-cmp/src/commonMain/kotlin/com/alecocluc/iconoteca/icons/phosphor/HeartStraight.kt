package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.HeartStraight: ImageVector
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
            ) {
                moveTo(225.84f, 54.13f)
                arcTo(62.07f, 62.07f, 0f, false, false, 138.32f, 54f)
                lineTo(128f, 63.58f)
                lineTo(117.68f, 54f)
                arcToRelative(62f, 62f, 0f, false, false, -87.58f, 87.8f)
                lineToRelative(89.35f, 90.65f)
                arcToRelative(12f, 12f, 0f, false, false, 17.1f, 0f)
                lineToRelative(89.29f, -90.59f)
                arcToRelative(62f, 62f, 0f, false, false, 0f, -87.7f)
                close()
                moveToRelative(-17f, 70.79f)
                lineTo(128f, 206.9f)
                lineTo(47.13f, 124.85f)
                arcToRelative(38f, 38f, 0f, false, true, 53.74f, -53.74f)
                curveToRelative(0.1f, 0.1f, 0.2f, 0.2f, 0.31f, 0.29f)
                lineToRelative(18.64f, 17.36f)
                arcToRelative(12f, 12f, 0f, false, false, 16.36f, 0f)
                lineTo(154.82f, 71.4f)
                curveToRelative(0.11f, -0.09f, 0.21f, -0.19f, 0.31f, -0.29f)
                arcToRelative(38f, 38f, 0f, true, true, 53.68f, 53.81f)
                close()
            }
        }.build()
        return _HeartStraight!!
    }

@Suppress("ObjectPropertyName")
private var _HeartStraight: ImageVector? = null
