package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.WheelchairPickup: ImageVector
    get() {
        if (_WheelchairPickup != null) {
            return _WheelchairPickup!!
        }
        _WheelchairPickup = ImageVector.Builder(
            name = "WheelchairPickup",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 226f)
                quadTo(230f, 226f, 208.5f, 204.5f)
                quadTo(187f, 183f, 187f, 153f)
                quadTo(187f, 123f, 208.5f, 101.5f)
                quadTo(230f, 80f, 260f, 80f)
                quadTo(290f, 80f, 311.5f, 101.5f)
                quadTo(333f, 123f, 333f, 153f)
                quadTo(333f, 183f, 311.5f, 204.5f)
                quadTo(290f, 226f, 260f, 226f)
                close()
                moveTo(200f, 880f)
                lineTo(200f, 600f)
                lineTo(120f, 600f)
                lineTo(120f, 347f)
                quadTo(120f, 322f, 137.5f, 304.5f)
                quadTo(155f, 287f, 180f, 287f)
                lineTo(340f, 287f)
                quadTo(365f, 287f, 382.5f, 304.5f)
                quadTo(400f, 322f, 400f, 347f)
                lineTo(400f, 470f)
                quadTo(349f, 503f, 316.5f, 560f)
                quadTo(284f, 617f, 284f, 684f)
                quadTo(284f, 724f, 295f, 757.5f)
                quadTo(306f, 791f, 320f, 814f)
                lineTo(320f, 880f)
                lineTo(200f, 880f)
                close()
                moveTo(540f, 880f)
                quadTo(459f, 880f, 401.5f, 823f)
                quadTo(344f, 766f, 344f, 684f)
                quadTo(344f, 624f, 381.5f, 568.5f)
                quadTo(419f, 513f, 490f, 495f)
                lineTo(490f, 561f)
                quadTo(449f, 575f, 426.5f, 611f)
                quadTo(404f, 647f, 404f, 684f)
                quadTo(404f, 741f, 443.5f, 780.5f)
                quadTo(483f, 820f, 540f, 820f)
                quadTo(600f, 820f, 640.5f, 773f)
                quadTo(681f, 726f, 670f, 660f)
                lineTo(730f, 660f)
                quadTo(743f, 745f, 684.5f, 812.5f)
                quadTo(626f, 880f, 540f, 880f)
                close()
                moveTo(854f, 794f)
                lineTo(743f, 630f)
                lineTo(520f, 630f)
                lineTo(520f, 330f)
                lineTo(580f, 330f)
                lineTo(580f, 570f)
                lineTo(777f, 570f)
                lineTo(904f, 761f)
                lineTo(854f, 794f)
                close()
            }
        }.build()
        return _WheelchairPickup!!
    }

@Suppress("ObjectPropertyName")
private var _WheelchairPickup: ImageVector? = null
