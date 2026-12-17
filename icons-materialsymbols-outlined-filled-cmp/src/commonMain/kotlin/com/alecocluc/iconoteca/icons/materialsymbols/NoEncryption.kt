package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NoEncryption: ImageVector
    get() {
        if (_NoEncryption != null) {
            return _NoEncryption!!
        }
        _NoEncryption = ImageVector.Builder(
            name = "NoEncryption",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(800f, 713f)
                lineTo(413f, 326f)
                lineTo(610f, 326f)
                lineTo(610f, 231f)
                quadTo(610f, 176f, 570.5f, 138f)
                quadTo(531f, 100f, 476f, 100f)
                quadTo(421f, 100f, 382f, 138f)
                quadTo(343f, 176f, 343f, 231f)
                lineTo(343f, 256f)
                lineTo(288f, 201f)
                quadTo(297f, 131f, 350.5f, 85.5f)
                quadTo(404f, 40f, 476f, 40f)
                quadTo(557f, 40f, 613.5f, 95.5f)
                quadTo(670f, 151f, 670f, 231f)
                lineTo(670f, 326f)
                lineTo(740f, 326f)
                quadTo(765f, 326f, 782.5f, 343.5f)
                quadTo(800f, 361f, 800f, 386f)
                lineTo(800f, 713f)
                close()
                moveTo(867f, 978f)
                lineTo(764f, 875f)
                quadTo(758f, 877f, 752f, 878.5f)
                quadTo(746f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                quadTo(195f, 880f, 177.5f, 862.5f)
                quadTo(160f, 845f, 160f, 820f)
                lineTo(160f, 386f)
                quadTo(160f, 363f, 176f, 345.5f)
                quadTo(192f, 328f, 215f, 326f)
                lineTo(-14f, 97f)
                lineTo(29f, 55f)
                lineTo(910f, 936f)
                lineTo(867f, 978f)
                close()
                moveTo(429f, 539f)
                quadTo(418f, 550f, 412.5f, 564f)
                quadTo(407f, 578f, 407f, 593f)
                quadTo(407f, 624f, 429f, 645.5f)
                quadTo(451f, 667f, 482f, 667f)
                quadTo(497f, 667f, 510.5f, 662f)
                quadTo(524f, 657f, 535f, 646f)
                lineTo(429f, 539f)
                close()
            }
        }.build()
        return _NoEncryption!!
    }

@Suppress("ObjectPropertyName")
private var _NoEncryption: ImageVector? = null
