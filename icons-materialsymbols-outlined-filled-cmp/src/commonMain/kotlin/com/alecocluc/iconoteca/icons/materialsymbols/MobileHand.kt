package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MobileHand: ImageVector
    get() {
        if (_MobileHand != null) {
            return _MobileHand!!
        }
        _MobileHand = ImageVector.Builder(
            name = "MobileHand",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 880f)
                quadTo(195f, 880f, 177.5f, 862.5f)
                quadTo(160f, 845f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 115f, 177.5f, 97.5f)
                quadTo(195f, 80f, 220f, 80f)
                lineTo(618f, 80f)
                quadTo(643f, 80f, 660.5f, 97.5f)
                quadTo(678f, 115f, 678f, 140f)
                lineTo(678f, 260f)
                lineTo(578f, 260f)
                lineTo(578f, 606f)
                lineTo(474f, 564f)
                quadTo(446f, 553f, 417f, 559f)
                quadTo(388f, 565f, 367f, 587f)
                lineTo(319f, 638f)
                lineTo(522f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(637f, 880f)
                quadTo(620f, 880f, 605f, 874f)
                quadTo(590f, 868f, 579f, 855f)
                lineTo(399f, 640f)
                lineTo(410f, 629f)
                quadTo(418f, 621f, 429.5f, 618f)
                quadTo(441f, 615f, 452f, 620f)
                lineTo(638f, 696f)
                lineTo(638f, 320f)
                lineTo(678f, 320f)
                quadTo(729f, 320f, 764.5f, 354.5f)
                quadTo(800f, 389f, 800f, 440f)
                lineTo(800f, 760f)
                quadTo(800f, 810f, 765f, 845f)
                quadTo(730f, 880f, 680f, 880f)
                lineTo(637f, 880f)
                close()
                moveTo(440.5f, 271.5f)
                quadTo(449f, 263f, 449f, 250f)
                quadTo(449f, 237f, 440.5f, 228.5f)
                quadTo(432f, 220f, 419f, 220f)
                quadTo(406f, 220f, 397.5f, 228.5f)
                quadTo(389f, 237f, 389f, 250f)
                quadTo(389f, 263f, 397.5f, 271.5f)
                quadTo(406f, 280f, 419f, 280f)
                quadTo(432f, 280f, 440.5f, 271.5f)
                close()
            }
        }.build()
        return _MobileHand!!
    }

@Suppress("ObjectPropertyName")
private var _MobileHand: ImageVector? = null
