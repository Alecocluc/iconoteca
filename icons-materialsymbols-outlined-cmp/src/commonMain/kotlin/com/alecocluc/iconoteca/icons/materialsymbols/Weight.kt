package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Weight: ImageVector
    get() {
        if (_Weight != null) {
            return _Weight!!
        }
        _Weight = ImageVector.Builder(
            name = "Weight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(217f, 780f)
                lineTo(743f, 780f)
                lineTo(680f, 340f)
                lineTo(280f, 340f)
                lineTo(217f, 780f)
                close()
                moveTo(480f, 280f)
                quadTo(505.5f, 280f, 522.75f, 262.75f)
                quadTo(540f, 245.5f, 540f, 220f)
                quadTo(540f, 194.5f, 522.75f, 177.25f)
                quadTo(505.5f, 160f, 480f, 160f)
                quadTo(454.5f, 160f, 437.25f, 177.25f)
                quadTo(420f, 194.5f, 420f, 220f)
                quadTo(420f, 245.5f, 437.25f, 262.75f)
                quadTo(454.5f, 280f, 480f, 280f)
                close()
                moveTo(584f, 280f)
                lineTo(680f, 280f)
                quadTo(703.11f, 280f, 720.05f, 294.5f)
                quadTo(737f, 309f, 740f, 332f)
                lineTo(802f, 772f)
                quadTo(806f, 799f, 788.38f, 819.5f)
                quadTo(770.75f, 840f, 743f, 840f)
                lineTo(217f, 840f)
                quadTo(189.25f, 840f, 171.63f, 819.5f)
                quadTo(154f, 799f, 158f, 772f)
                lineTo(220f, 332f)
                quadTo(223f, 309f, 239.95f, 294.5f)
                quadTo(256.89f, 280f, 280f, 280f)
                lineTo(376f, 280f)
                quadTo(368f, 266f, 364f, 251.43f)
                quadTo(360f, 236.87f, 360f, 220f)
                quadTo(360f, 170f, 395f, 135f)
                quadTo(430f, 100f, 480f, 100f)
                quadTo(530f, 100f, 565f, 135f)
                quadTo(600f, 170f, 600f, 220f)
                quadTo(600f, 237f, 596f, 251.5f)
                quadTo(592f, 266f, 584f, 280f)
                close()
                moveTo(217f, 780f)
                lineTo(743f, 780f)
                lineTo(217f, 780f)
                close()
            }
        }.build()
        return _Weight!!
    }

@Suppress("ObjectPropertyName")
private var _Weight: ImageVector? = null
