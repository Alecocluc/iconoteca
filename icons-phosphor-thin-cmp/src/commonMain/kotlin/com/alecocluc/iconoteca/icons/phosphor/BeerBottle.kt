package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.BeerBottle: ImageVector
    get() {
        if (_BeerBottle != null) {
            return _BeerBottle!!
        }
        _BeerBottle = ImageVector.Builder(
            name = "BeerBottle",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(242.83f, 45.17f)
                lineToRelative(-32f, -32f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineToRelative(4.74f, 4.74f)
                lineTo(150.33f, 68.26f)
                lineToRelative(-39.11f, 7.82f)
                arcToRelative(4f, 4f, 0f, false, false, -2f, 1.09f)
                lineTo(25.86f, 160.49f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, 28.28f)
                lineToRelative(41.37f, 41.37f)
                arcToRelative(20f, 20f, 0f, false, false, 28.28f, 0f)
                lineToRelative(83.32f, -83.31f)
                arcToRelative(4f, 4f, 0f, false, false, 1.09f, -2.05f)
                lineToRelative(7.82f, -39.11f)
                lineToRelative(44.69f, -59.58f)
                lineToRelative(4.74f, 4.74f)
                arcToRelative(4f, 4f, 0f, true, false, 5.66f, -5.66f)
                close()
                moveToRelative(-153f, 179.31f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineTo(31.51f, 183.11f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -17f)
                lineTo(40f, 157.66f)
                lineTo(98.34f, 216f)
                close()
                moveTo(104f, 210.34f)
                lineTo(45.66f, 152f)
                lineTo(96f, 101.66f)
                lineTo(154.34f, 160f)
                close()
                moveTo(180.8f, 101.6f)
                arcToRelative(3.89f, 3.89f, 0f, false, false, -0.72f, 1.62f)
                lineTo(172.32f, 142f)
                lineTo(160f, 154.34f)
                lineTo(101.66f, 96f)
                lineTo(114f, 83.68f)
                lineToRelative(38.81f, -7.76f)
                arcToRelative(3.89f, 3.89f, 0f, false, false, 1.62f, -0.72f)
                lineToRelative(61.22f, -45.92f)
                lineToRelative(11.1f, 11.1f)
                close()
            }
        }.build()
        return _BeerBottle!!
    }

@Suppress("ObjectPropertyName")
private var _BeerBottle: ImageVector? = null
