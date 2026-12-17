package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BeerBottle: ImageVector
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
                moveTo(244.24f, 43.76f)
                lineToRelative(-32f, -32f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                lineToRelative(3.11f, 3.11f)
                lineToRelative(-57.38f, 43f)
                lineToRelative(-38.67f, 7.74f)
                arcToRelative(5.92f, 5.92f, 0f, false, false, -3.06f, 1.64f)
                lineTo(24.44f, 159.07f)
                arcToRelative(22f, 22f, 0f, false, false, 0f, 31.11f)
                lineToRelative(41.38f, 41.38f)
                arcToRelative(22f, 22f, 0f, false, false, 31.11f, 0f)
                lineToRelative(83.31f, -83.32f)
                arcToRelative(5.92f, 5.92f, 0f, false, false, 1.64f, -3.06f)
                lineToRelative(7.74f, -38.67f)
                lineToRelative(43f, -57.38f)
                lineToRelative(3.11f, 3.11f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                close()
                moveTo(88.44f, 223.07f)
                arcToRelative(10f, 10f, 0f, false, true, -14.14f, 0f)
                lineTo(32.93f, 181.7f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -14.14f)
                lineTo(40f, 160.49f)
                lineTo(95.51f, 216f)
                close()
                moveTo(104f, 207.51f)
                lineTo(48.49f, 152f)
                lineTo(96f, 104.49f)
                lineTo(151.51f, 160f)
                close()
                moveTo(179.2f, 100.4f)
                arcToRelative(5.88f, 5.88f, 0f, false, false, -1.08f, 2.42f)
                lineTo(170.47f, 141f)
                lineTo(160f, 151.51f)
                lineTo(104.49f, 96f)
                lineTo(115f, 85.53f)
                lineToRelative(38.22f, -7.65f)
                arcToRelative(5.88f, 5.88f, 0f, false, false, 2.42f, -1.08f)
                lineToRelative(59.84f, -44.88f)
                lineToRelative(8.64f, 8.64f)
                close()
            }
        }.build()
        return _BeerBottle!!
    }

@Suppress("ObjectPropertyName")
private var _BeerBottle: ImageVector? = null
