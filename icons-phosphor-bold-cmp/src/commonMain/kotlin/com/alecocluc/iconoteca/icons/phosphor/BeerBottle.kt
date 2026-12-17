package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.BeerBottle: ImageVector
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
                moveTo(248.49f, 39.51f)
                lineToRelative(-32f, -32f)
                arcToRelative(12f, 12f, 0f, false, false, -18.55f, 15f)
                lineTo(147f, 60.77f)
                lineToRelative(-37.33f, 7.46f)
                arcToRelative(12.09f, 12.09f, 0f, false, false, -6.14f, 3.28f)
                lineTo(20.2f, 154.83f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, 39.6f)
                lineTo(61.57f, 235.8f)
                arcToRelative(28f, 28f, 0f, false, false, 39.6f, 0f)
                lineToRelative(83.32f, -83.31f)
                arcToRelative(12.09f, 12.09f, 0f, false, false, 3.28f, -6.14f)
                lineTo(195.23f, 109f)
                lineToRelative(38.23f, -51f)
                arcToRelative(12f, 12f, 0f, false, false, 15f, -18.55f)
                close()
                moveTo(112f, 191f)
                lineTo(65f, 144f)
                lineToRelative(31f, -31f)
                lineToRelative(47f, 47f)
                close()
                moveTo(81.37f, 220f)
                arcToRelative(4f, 4f, 0f, false, true, -2.83f, -1.17f)
                lineTo(37.17f, 177.46f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.66f)
                lineTo(48f, 161f)
                lineToRelative(47f, 47f)
                lineTo(84.2f, 218.83f)
                arcTo(4f, 4f, 0f, false, true, 81.37f, 220f)
                close()
                moveToRelative(93f, -123.2f)
                arcToRelative(12f, 12f, 0f, false, false, -2.17f, 4.85f)
                lineTo(165f, 138.08f)
                lineTo(160f, 143f)
                lineTo(113f, 96f)
                lineToRelative(5f, -5f)
                lineToRelative(36.43f, -7.28f)
                arcToRelative(12f, 12f, 0f, false, false, 4.85f, -2.17f)
                lineToRelative(55.67f, -41.76f)
                lineToRelative(1.29f, 1.29f)
                close()
            }
        }.build()
        return _BeerBottle!!
    }

@Suppress("ObjectPropertyName")
private var _BeerBottle: ImageVector? = null
