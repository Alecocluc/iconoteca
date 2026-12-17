package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.LaptopChromebook: ImageVector
    get() {
        if (_LaptopChromebook != null) {
            return _LaptopChromebook!!
        }
        _LaptopChromebook = ImageVector.Builder(
            name = "LaptopChromebook",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(30f, 800f)
                quadTo(17.25f, 800f, 8.63f, 791.32f)
                quadTo(0f, 782.65f, 0f, 769.82f)
                quadTo(0f, 757f, 8.63f, 748.5f)
                quadTo(17.25f, 740f, 30f, 740f)
                lineTo(80f, 740f)
                lineTo(80f, 180f)
                quadTo(80f, 155.25f, 97.63f, 137.62f)
                quadTo(115.25f, 120f, 140f, 120f)
                lineTo(820f, 120f)
                quadTo(844.75f, 120f, 862.38f, 137.62f)
                quadTo(880f, 155.25f, 880f, 180f)
                lineTo(880f, 740f)
                lineTo(930f, 740f)
                quadTo(942.75f, 740f, 951.38f, 748.68f)
                quadTo(960f, 757.35f, 960f, 770.18f)
                quadTo(960f, 783f, 951.38f, 791.5f)
                quadTo(942.75f, 800f, 930f, 800f)
                lineTo(30f, 800f)
                close()
                moveTo(416.59f, 740f)
                lineTo(545.41f, 740f)
                quadTo(554f, 740f, 560f, 734f)
                quadTo(566f, 728f, 566f, 719f)
                quadTo(566f, 710f, 560f, 704f)
                quadTo(554f, 698f, 545.41f, 698f)
                lineTo(416.59f, 698f)
                quadTo(408f, 698f, 402f, 704f)
                quadTo(396f, 710f, 396f, 719f)
                quadTo(396f, 728f, 402f, 734f)
                quadTo(408f, 740f, 416.59f, 740f)
                close()
                moveTo(144f, 638f)
                lineTo(824f, 638f)
                lineTo(824f, 180f)
                lineTo(144f, 180f)
                lineTo(144f, 638f)
                close()
                moveTo(484f, 409f)
                close()
            }
        }.build()
        return _LaptopChromebook!!
    }

@Suppress("ObjectPropertyName")
private var _LaptopChromebook: ImageVector? = null
