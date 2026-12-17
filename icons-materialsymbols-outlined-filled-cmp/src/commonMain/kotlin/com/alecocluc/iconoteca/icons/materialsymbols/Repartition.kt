package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Repartition: ImageVector
    get() {
        if (_Repartition != null) {
            return _Repartition!!
        }
        _Repartition = ImageVector.Builder(
            name = "Repartition",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 560f)
                lineTo(120f, 500f)
                lineTo(678f, 500f)
                quadTo(720.08f, 500f, 750.04f, 470.05f)
                quadTo(780f, 440.11f, 780f, 398.05f)
                quadTo(780f, 356f, 750.04f, 326f)
                quadTo(720.08f, 296f, 678f, 296f)
                lineTo(195f, 296f)
                lineTo(269f, 369f)
                lineTo(226f, 412f)
                lineTo(80f, 266f)
                lineTo(226f, 120f)
                lineTo(269f, 162f)
                lineTo(195f, 236f)
                lineTo(678f, 236f)
                quadTo(744.83f, 236f, 792.41f, 283.62f)
                quadTo(840f, 331.25f, 840f, 398.12f)
                quadTo(840f, 465f, 792.41f, 512.5f)
                quadTo(744.83f, 560f, 678f, 560f)
                lineTo(120f, 560f)
                close()
                moveTo(120f, 880f)
                lineTo(120f, 640f)
                lineTo(840f, 640f)
                lineTo(840f, 880f)
                lineTo(120f, 880f)
                close()
                moveTo(180f, 820f)
                lineTo(343f, 820f)
                lineTo(343f, 700f)
                lineTo(180f, 700f)
                lineTo(180f, 820f)
                close()
                moveTo(403f, 820f)
                lineTo(556f, 820f)
                lineTo(556f, 700f)
                lineTo(403f, 700f)
                lineTo(403f, 820f)
                close()
                moveTo(617f, 820f)
                lineTo(780f, 820f)
                lineTo(780f, 700f)
                lineTo(617f, 700f)
                lineTo(617f, 820f)
                close()
            }
        }.build()
        return _Repartition!!
    }

@Suppress("ObjectPropertyName")
private var _Repartition: ImageVector? = null
