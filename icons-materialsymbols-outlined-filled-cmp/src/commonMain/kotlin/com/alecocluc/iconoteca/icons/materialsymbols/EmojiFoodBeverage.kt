package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.EmojiFoodBeverage: ImageVector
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
                moveTo(724f, 340f)
                lineTo(820f, 340f)
                lineTo(820f, 180f)
                lineTo(724f, 180f)
                lineTo(724f, 340f)
                close()
                moveTo(311f, 700f)
                quadTo(248f, 700f, 204f, 656.5f)
                quadTo(160f, 613f, 160f, 550f)
                lineTo(160f, 120f)
                lineTo(357f, 120f)
                lineTo(357f, 213f)
                lineTo(285f, 271f)
                quadTo(282f, 273f, 276f, 289f)
                lineTo(276f, 439f)
                quadTo(276f, 448.6f, 283f, 455.8f)
                quadTo(290f, 463f, 301f, 463f)
                lineTo(452f, 463f)
                quadTo(463f, 463f, 470f, 455.8f)
                quadTo(477f, 448.6f, 477f, 439f)
                lineTo(477f, 289f)
                quadTo(477f, 286f, 468f, 271f)
                lineTo(397f, 213f)
                lineTo(397f, 120f)
                lineTo(820f, 120f)
                quadTo(844.75f, 120f, 862.38f, 137.62f)
                quadTo(880f, 155.25f, 880f, 180f)
                lineTo(880f, 340f)
                quadTo(880f, 364.75f, 862.38f, 382.37f)
                quadTo(844.75f, 400f, 820f, 400f)
                lineTo(724f, 400f)
                lineTo(724f, 550f)
                quadTo(724f, 613f, 680f, 656.5f)
                quadTo(636f, 700f, 573f, 700f)
                lineTo(311f, 700f)
                close()
            }
        }.build()
        return _EmojiFoodBeverage!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiFoodBeverage: ImageVector? = null
