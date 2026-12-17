package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HumidityLow: ImageVector
    get() {
        if (_HumidityLow != null) {
            return _HumidityLow!!
        }
        _HumidityLow = ImageVector.Builder(
            name = "HumidityLow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 860f)
                quadTo(347f, 860f, 253.5f, 768.29f)
                quadTo(160f, 676.58f, 160f, 545f)
                quadTo(160f, 482f, 184.5f, 424.5f)
                quadTo(209f, 367f, 254f, 322f)
                lineTo(438f, 141f)
                quadTo(446.96f, 132.87f, 457.78f, 128.43f)
                quadTo(468.61f, 124f, 479.8f, 124f)
                quadTo(491f, 124f, 501.96f, 128.43f)
                quadTo(512.93f, 132.87f, 522f, 141f)
                lineTo(706f, 322f)
                quadTo(751f, 367f, 775.5f, 424.5f)
                quadTo(800f, 482f, 800f, 545f)
                quadTo(800f, 677f, 706.5f, 768.5f)
                quadTo(613f, 860f, 480f, 860f)
                close()
                moveTo(664f, 725.93f)
                quadTo(740f, 651.87f, 740f, 544.82f)
                quadTo(740f, 494f, 720.5f, 448f)
                quadTo(701f, 402f, 666f, 367f)
                lineTo(480f, 184f)
                lineTo(294f, 367f)
                quadTo(259f, 402f, 239.5f, 448f)
                quadTo(220f, 493.99f, 220f, 544.86f)
                quadTo(220f, 652f, 295.76f, 726f)
                quadTo(371.53f, 800f, 479.76f, 800f)
                quadTo(588f, 800f, 664f, 725.93f)
                close()
            }
        }.build()
        return _HumidityLow!!
    }

@Suppress("ObjectPropertyName")
private var _HumidityLow: ImageVector? = null
