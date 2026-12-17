package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MobileHand: ImageVector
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
                lineTo(678f, 230f)
                quadTo(678f, 243f, 669.5f, 251.5f)
                quadTo(661f, 260f, 648f, 260f)
                lineTo(638f, 260f)
                quadTo(613f, 260f, 595.5f, 277.5f)
                quadTo(578f, 295f, 578f, 320f)
                lineTo(578f, 606f)
                lineTo(474f, 564f)
                quadTo(446f, 553f, 417f, 559f)
                quadTo(388f, 565f, 367f, 587f)
                lineTo(356f, 599f)
                quadTo(340f, 616f, 339f, 638.5f)
                quadTo(338f, 661f, 353f, 679f)
                lineTo(481f, 831f)
                quadTo(493f, 846f, 485f, 863f)
                quadTo(477f, 880f, 458f, 880f)
                lineTo(220f, 880f)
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
                moveTo(637f, 880f)
                quadTo(620f, 880f, 605f, 874f)
                quadTo(590f, 868f, 579f, 855f)
                lineTo(409f, 652f)
                quadTo(404f, 647f, 404.5f, 640.5f)
                quadTo(405f, 634f, 410f, 629f)
                quadTo(418f, 621f, 429.5f, 618f)
                quadTo(441f, 615f, 452f, 620f)
                lineTo(597f, 679f)
                quadTo(612f, 685f, 625f, 676f)
                quadTo(638f, 667f, 638f, 651f)
                lineTo(638f, 350f)
                quadTo(638f, 337f, 646.5f, 328.5f)
                quadTo(655f, 320f, 668f, 320f)
                lineTo(678f, 320f)
                quadTo(729f, 320f, 764.5f, 354.5f)
                quadTo(800f, 389f, 800f, 440f)
                lineTo(800f, 760f)
                quadTo(800f, 810f, 765f, 845f)
                quadTo(730f, 880f, 680f, 880f)
                lineTo(637f, 880f)
                close()
            }
        }.build()
        return _MobileHand!!
    }

@Suppress("ObjectPropertyName")
private var _MobileHand: ImageVector? = null
