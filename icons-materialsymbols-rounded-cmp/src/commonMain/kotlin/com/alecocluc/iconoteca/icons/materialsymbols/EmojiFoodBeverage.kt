package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.EmojiFoodBeverage: ImageVector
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
                moveTo(190f, 840f)
                quadTo(177.25f, 840f, 168.63f, 831.32f)
                quadTo(160f, 822.65f, 160f, 809.82f)
                quadTo(160f, 797f, 168.63f, 788.5f)
                quadTo(177.25f, 780f, 190f, 780f)
                lineTo(770f, 780f)
                quadTo(782.75f, 780f, 791.38f, 788.68f)
                quadTo(800f, 797.35f, 800f, 810.18f)
                quadTo(800f, 823f, 791.38f, 831.5f)
                quadTo(782.75f, 840f, 770f, 840f)
                lineTo(190f, 840f)
                close()
                moveTo(311f, 700f)
                quadTo(248f, 700f, 204f, 656.5f)
                quadTo(160f, 613f, 160f, 550f)
                lineTo(160f, 187f)
                quadTo(160f, 159.15f, 179.57f, 139.57f)
                quadTo(199.15f, 120f, 227f, 120f)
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
                moveTo(311f, 180f)
                lineTo(664f, 180f)
                lineTo(220f, 180f)
                lineTo(311f, 180f)
                close()
                moveTo(724f, 340f)
                lineTo(820f, 340f)
                lineTo(820f, 180f)
                lineTo(724f, 180f)
                lineTo(724f, 340f)
                close()
                moveTo(572.98f, 640f)
                quadTo(609f, 640f, 636.5f, 612.5f)
                quadTo(664f, 585f, 664f, 550f)
                lineTo(664f, 180f)
                lineTo(397f, 180f)
                lineTo(397f, 213f)
                lineTo(468f, 271f)
                quadTo(469f, 272f, 477f, 289f)
                lineTo(477f, 439f)
                quadTo(477f, 448.6f, 470f, 455.8f)
                quadTo(463f, 463f, 452f, 463f)
                lineTo(301f, 463f)
                quadTo(290f, 463f, 283f, 455.8f)
                quadTo(276f, 448.6f, 276f, 439f)
                lineTo(276f, 289f)
                quadTo(276f, 285f, 285f, 271f)
                lineTo(357f, 213f)
                lineTo(357f, 180f)
                lineTo(220f, 180f)
                lineTo(220f, 550f)
                quadTo(220f, 585f, 248f, 612.5f)
                quadTo(276f, 640f, 311f, 640f)
                lineTo(572.98f, 640f)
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
