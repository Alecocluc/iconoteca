package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.HeartMinus: ImageVector
    get() {
        if (_HeartMinus != null) {
            return _HeartMinus!!
        }
        _HeartMinus = ImageVector.Builder(
            name = "HeartMinus",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(630f, 550f)
                quadTo(617.25f, 550f, 608.63f, 541.32f)
                quadTo(600f, 532.65f, 600f, 519.82f)
                quadTo(600f, 507f, 608.63f, 498.5f)
                quadTo(617.25f, 490f, 630f, 490f)
                lineTo(890f, 490f)
                quadTo(902.75f, 490f, 911.38f, 498.68f)
                quadTo(920f, 507.35f, 920f, 520.18f)
                quadTo(920f, 533f, 911.38f, 541.5f)
                quadTo(902.75f, 550f, 890f, 550f)
                lineTo(630f, 550f)
                close()
                moveTo(433f, 470f)
                close()
                moveTo(40f, 335f)
                quadTo(40f, 245f, 100.5f, 182.5f)
                quadTo(161f, 120f, 250f, 120f)
                quadTo(307f, 120f, 355.5f, 146.5f)
                quadTo(404f, 173f, 440f, 224f)
                quadTo(482f, 170f, 529f, 145f)
                quadTo(576f, 120f, 629.82f, 120f)
                quadTo(724f, 120f, 782.5f, 185.5f)
                quadTo(841f, 251f, 840f, 340f)
                quadTo(840f, 353f, 838.5f, 365f)
                quadTo(837f, 377f, 834f, 390f)
                quadTo(831f, 404f, 820f, 409f)
                quadTo(809f, 414f, 798f, 411.5f)
                quadTo(787f, 409f, 779.5f, 399.5f)
                quadTo(772f, 390f, 775f, 374f)
                quadTo(777f, 364f, 778f, 353.97f)
                quadTo(779f, 343.94f, 779f, 333f)
                quadTo(779f, 272f, 736f, 226f)
                quadTo(693f, 180f, 630f, 180f)
                quadTo(577f, 180f, 535f, 211f)
                quadTo(493f, 242f, 468f, 290f)
                quadTo(463f, 298f, 455.32f, 303f)
                quadTo(447.64f, 308f, 439f, 308f)
                quadTo(430f, 308f, 423f, 303f)
                quadTo(416f, 298f, 411f, 290f)
                quadTo(386f, 242f, 344.5f, 211f)
                quadTo(303f, 180f, 249.85f, 180f)
                quadTo(184f, 180f, 142f, 224.5f)
                quadTo(100f, 269f, 100f, 335f)
                quadTo(100f, 374f, 115.5f, 411f)
                quadTo(131f, 448f, 169.39f, 495.07f)
                quadTo(207.78f, 542.13f, 273.89f, 605.07f)
                quadTo(340f, 668f, 440f, 760f)
                lineTo(537f, 675f)
                quadTo(545f, 667f, 556.93f, 667.72f)
                quadTo(568.85f, 668.44f, 577.05f, 676.36f)
                quadTo(586f, 685f, 586f, 698f)
                quadTo(586f, 711f, 576f, 719f)
                lineTo(481f, 803f)
                quadTo(472f, 811f, 461.25f, 814.5f)
                quadTo(450.5f, 818f, 439.75f, 818f)
                quadTo(429f, 818f, 418.59f, 814.19f)
                quadTo(408.18f, 810.38f, 400f, 802f)
                quadTo(356f, 761f, 294.5f, 708f)
                quadTo(233f, 655f, 176.5f, 594.5f)
                quadTo(120f, 534f, 80f, 467.5f)
                quadTo(40f, 401f, 40f, 335f)
                close()
            }
        }.build()
        return _HeartMinus!!
    }

@Suppress("ObjectPropertyName")
private var _HeartMinus: ImageVector? = null
