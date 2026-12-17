package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.HandCoins: ImageVector
    get() {
        if (_HandCoins != null) {
            return _HandCoins!!
        }
        _HandCoins = ImageVector.Builder(
            name = "HandCoins",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232.76f, 137.88f)
                arcTo(28.39f, 28.39f, 0f, false, false, 208.13f, 133f)
                lineTo(172f, 141.26f)
                curveToRelative(0f, -0.42f, 0f, -0.84f, 0f, -1.26f)
                arcToRelative(32f, 32f, 0f, false, false, -32f, -32f)
                horizontalLineTo(89.94f)
                arcToRelative(35.76f, 35.76f, 0f, false, false, -25.45f, 10.54f)
                lineTo(43f, 140f)
                horizontalLineTo(20f)
                arcTo(20f, 20f, 0f, false, false, 0f, 160f)
                verticalLineToRelative(40f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(120f)
                arcToRelative(11.89f, 11.89f, 0f, false, false, 2.91f, -0.36f)
                lineToRelative(64f, -16f)
                arcToRelative(11.4f, 11.4f, 0f, false, false, 1.79f, -0.6f)
                lineToRelative(38.82f, -16.54f)
                curveToRelative(0.23f, -0.09f, 0.45f, -0.19f, 0.67f, -0.3f)
                arcToRelative(28.61f, 28.61f, 0f, false, false, 4.57f, -48.32f)
                close()
                moveTo(24f, 164f)
                horizontalLineTo(36f)
                verticalLineToRelative(32f)
                horizontalLineTo(24f)
                close()
                moveToRelative(193.68f, 0.61f)
                lineToRelative(-37.51f, 16f)
                lineTo(118.52f, 196f)
                horizontalLineTo(60f)
                verticalLineTo(157f)
                lineToRelative(21.46f, -21.46f)
                arcTo(11.93f, 11.93f, 0f, false, true, 89.94f, 132f)
                horizontalLineTo(140f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(112f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(32f)
                arcToRelative(12.19f, 12.19f, 0f, false, false, 2.69f, -0.3f)
                lineToRelative(67f, -15.41f)
                lineToRelative(0.47f, -0.12f)
                arcToRelative(4.61f, 4.61f, 0f, false, true, 5.82f, 4.44f)
                arcTo(4.58f, 4.58f, 0f, false, true, 217.68f, 164.61f)
                close()
                moveTo(164f, 100f)
                curveToRelative(1.1f, 0f, 2.2f, -0.06f, 3.28f, -0.15f)
                arcTo(40f, 40f, 0f, true, false, 204f, 44f)
                curveToRelative(-1.1f, 0f, -2.18f, 0.06f, -3.26f, 0.14f)
                arcTo(40f, 40f, 0f, true, false, 164f, 100f)
                close()
                moveToRelative(56f, -16f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 220f, 84f)
                close()
                moveTo(164f, 44f)
                arcToRelative(16f, 16f, 0f, false, true, 14.5f, 9.21f)
                arcTo(40f, 40f, 0f, false, false, 164.81f, 76f)
                curveToRelative(-0.27f, 0f, -0.54f, 0f, -0.81f, 0f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, -32f)
                close()
            }
        }.build()
        return _HandCoins!!
    }

@Suppress("ObjectPropertyName")
private var _HandCoins: ImageVector? = null
