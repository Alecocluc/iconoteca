package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.EmojiFoodBeverage: ImageVector
    get() {
        if (_EmojiFoodBeverage != null) {
            return _EmojiFoodBeverage!!
        }
        _EmojiFoodBeverage = ImageVector.Builder(
            name = "EmojiFoodBeverage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 840f)
                lineTo(160f, 780f)
                lineTo(800f, 780f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(160f, 700f)
                lineTo(160f, 120f)
                lineTo(820f, 120f)
                quadTo(844.75f, 120f, 862.38f, 137.62f)
                quadTo(880f, 155.25f, 880f, 180f)
                lineTo(880f, 340f)
                quadTo(880f, 364.75f, 862.38f, 382.37f)
                quadTo(844.75f, 400f, 820f, 400f)
                lineTo(724f, 400f)
                lineTo(724f, 700f)
                lineTo(160f, 700f)
                close()
                moveTo(220f, 180f)
                lineTo(664f, 180f)
                lineTo(220f, 180f)
                close()
                moveTo(724f, 340f)
                lineTo(820f, 340f)
                lineTo(820f, 180f)
                lineTo(724f, 180f)
                lineTo(724f, 340f)
                close()
                moveTo(664f, 640f)
                lineTo(664f, 180f)
                lineTo(397f, 180f)
                lineTo(397f, 213f)
                lineTo(477f, 278f)
                lineTo(477f, 463f)
                lineTo(276f, 463f)
                lineTo(276f, 278f)
                lineTo(357f, 213f)
                lineTo(357f, 180f)
                lineTo(220f, 180f)
                lineTo(220f, 640f)
                lineTo(664f, 640f)
                close()
                moveTo(357f, 180f)
                lineTo(397f, 180f)
                lineTo(357f, 180f)
                close()
            }
        }.build()
        return _EmojiFoodBeverage!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiFoodBeverage: ImageVector? = null
