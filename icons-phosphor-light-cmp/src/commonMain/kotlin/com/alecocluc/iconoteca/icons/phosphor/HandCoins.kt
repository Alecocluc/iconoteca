package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.HandCoins: ImageVector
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
                moveTo(229.12f, 142.65f)
                arcToRelative(22.43f, 22.43f, 0f, false, false, -19.55f, -3.88f)
                lineToRelative(-45.24f, 10.4f)
                arcTo(26f, 26f, 0f, false, false, 140f, 114f)
                horizontalLineTo(89.94f)
                arcToRelative(29.78f, 29.78f, 0f, false, false, -21.21f, 8.79f)
                lineTo(45.52f, 146f)
                horizontalLineTo(16f)
                arcTo(14f, 14f, 0f, false, false, 2f, 160f)
                verticalLineToRelative(40f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(120f)
                arcToRelative(6f, 6f, 0f, false, false, 1.46f, -0.18f)
                lineToRelative(64f, -16f)
                arcToRelative(7.16f, 7.16f, 0f, false, false, 0.89f, -0.3f)
                lineTo(225.17f, 181f)
                lineToRelative(0.33f, -0.15f)
                arcToRelative(22.6f, 22.6f, 0f, false, false, 3.62f, -38.18f)
                close()
                moveTo(14f, 200f)
                verticalLineTo(160f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(42f)
                verticalLineToRelative(44f)
                horizontalLineTo(16f)
                arcTo(2f, 2f, 0f, false, true, 14f, 200f)
                close()
                moveToRelative(206.28f, -30f)
                lineToRelative(-38.2f, 16.27f)
                lineTo(119.26f, 202f)
                horizontalLineTo(54f)
                verticalLineTo(154.49f)
                lineToRelative(23.21f, -23.22f)
                arcTo(17.88f, 17.88f, 0f, false, true, 89.94f, 126f)
                horizontalLineTo(140f)
                arcToRelative(14f, 14f, 0f, false, true, 0f, 28f)
                horizontalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, false, 1.34f, -0.15f)
                lineToRelative(67f, -15.41f)
                lineToRelative(0.24f, -0.06f)
                arcTo(10.6f, 10.6f, 0f, false, true, 220.28f, 170f)
                close()
                moveTo(164f, 94f)
                arcToRelative(34.54f, 34.54f, 0f, false, false, 7.28f, -0.78f)
                arcToRelative(34f, 34f, 0f, true, false, 25.46f, -42.43f)
                arcTo(34f, 34f, 0f, true, false, 164f, 94f)
                close()
                moveToRelative(62f, -10f)
                arcToRelative(22f, 22f, 0f, true, true, -22f, -22f)
                arcTo(22f, 22f, 0f, false, true, 226f, 84f)
                close()
                moveTo(164f, 38f)
                arcToRelative(21.94f, 21.94f, 0f, false, true, 21.51f, 17.49f)
                arcToRelative(34f, 34f, 0f, false, false, -15.38f, 25.65f)
                arcTo(22f, 22f, 0f, true, true, 164f, 38f)
                close()
            }
        }.build()
        return _HandCoins!!
    }

@Suppress("ObjectPropertyName")
private var _HandCoins: ImageVector? = null
