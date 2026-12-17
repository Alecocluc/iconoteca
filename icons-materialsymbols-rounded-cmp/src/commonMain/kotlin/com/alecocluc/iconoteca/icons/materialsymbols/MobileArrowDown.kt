package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MobileArrowDown: ImageVector
    get() {
        if (_MobileArrowDown != null) {
            return _MobileArrowDown!!
        }
        _MobileArrowDown = ImageVector.Builder(
            name = "MobileArrowDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 920f)
                quadTo(235.25f, 920f, 217.63f, 902.37f)
                quadTo(200f, 884.75f, 200f, 860f)
                lineTo(200f, 100f)
                quadTo(200f, 76f, 218f, 58f)
                quadTo(236f, 40f, 260f, 40f)
                lineTo(698f, 40f)
                quadTo(722.75f, 40f, 740.38f, 57.62f)
                quadTo(758f, 75.25f, 758f, 100f)
                lineTo(758f, 250f)
                quadTo(776f, 253f, 788f, 266.95f)
                quadTo(800f, 280.91f, 800f, 298.58f)
                lineTo(800f, 373f)
                quadTo(800f, 392f, 788f, 406f)
                quadTo(776f, 420f, 758f, 423f)
                lineTo(758f, 860f)
                quadTo(758f, 884.75f, 740.38f, 902.37f)
                quadTo(722.75f, 920f, 698f, 920f)
                lineTo(260f, 920f)
                close()
                moveTo(260f, 860f)
                lineTo(698f, 860f)
                lineTo(698f, 100f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
                moveTo(260f, 860f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
                moveTo(491f, 628f)
                quadTo(496f, 626f, 501f, 621f)
                lineTo(614f, 508f)
                quadTo(623f, 499f, 623f, 486.5f)
                quadTo(623f, 474f, 614f, 465f)
                quadTo(605f, 456f, 592.5f, 456f)
                quadTo(580f, 456f, 571f, 465f)
                lineTo(510f, 526f)
                lineTo(510f, 362f)
                quadTo(510f, 349.25f, 501.32f, 340.62f)
                quadTo(492.65f, 332f, 479.82f, 332f)
                quadTo(467f, 332f, 458.5f, 340.62f)
                quadTo(450f, 349.25f, 450f, 362f)
                lineTo(450f, 526f)
                lineTo(389f, 465f)
                quadTo(380f, 456f, 368f, 456.5f)
                quadTo(356f, 457f, 347f, 466f)
                quadTo(338f, 475f, 338f, 487.5f)
                quadTo(338f, 500f, 347f, 509f)
                lineTo(459f, 621f)
                quadTo(464f, 626f, 469.13f, 628f)
                quadTo(474.27f, 630f, 480.13f, 630f)
                quadTo(486f, 630f, 491f, 628f)
                close()
            }
        }.build()
        return _MobileArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _MobileArrowDown: ImageVector? = null
