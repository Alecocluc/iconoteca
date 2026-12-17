package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.DonutSmall: ImageVector
    get() {
        if (_DonutSmall != null) {
            return _DonutSmall!!
        }
        _DonutSmall = ImageVector.Builder(
            name = "DonutSmall",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(521f, 118f)
                quadTo(521f, 103f, 532.5f, 93.5f)
                quadTo(544f, 84f, 558f, 87f)
                quadTo(679f, 110f, 764.5f, 197f)
                quadTo(850f, 284f, 873f, 405f)
                quadTo(875f, 419f, 866.5f, 429f)
                quadTo(858f, 439f, 843f, 439f)
                lineTo(600f, 439f)
                quadTo(597f, 439f, 595f, 437.5f)
                quadTo(593f, 436f, 592f, 433f)
                quadTo(584f, 411f, 566.5f, 395f)
                quadTo(549f, 379f, 527f, 371f)
                quadTo(524f, 370f, 522.5f, 368f)
                quadTo(521f, 366f, 521f, 363f)
                lineTo(521f, 118f)
                close()
                moveTo(399f, 872f)
                quadTo(261f, 845f, 171f, 736f)
                quadTo(81f, 627f, 81f, 483f)
                quadTo(81f, 338f, 170.5f, 227f)
                quadTo(260f, 116f, 399f, 88f)
                quadTo(415f, 85f, 427f, 95f)
                quadTo(439f, 105f, 439f, 121f)
                lineTo(439f, 364f)
                lineTo(435f, 371f)
                quadTo(402f, 385f, 381.5f, 416f)
                quadTo(361f, 447f, 361f, 483f)
                quadTo(361f, 518f, 381.5f, 546f)
                quadTo(402f, 574f, 434f, 588f)
                quadTo(435f, 588f, 439f, 595f)
                lineTo(439f, 839f)
                quadTo(439f, 855f, 427f, 865f)
                quadTo(415f, 875f, 399f, 872f)
                close()
                moveTo(555f, 873f)
                quadTo(541f, 875f, 531f, 866.5f)
                quadTo(521f, 858f, 521f, 844f)
                lineTo(521f, 597f)
                quadTo(521f, 594f, 523f, 591.5f)
                quadTo(525f, 589f, 528f, 588f)
                quadTo(551f, 580f, 567.5f, 564.5f)
                quadTo(584f, 549f, 592f, 527f)
                lineTo(600f, 521f)
                lineTo(843f, 521f)
                quadTo(857f, 521f, 866.5f, 532.5f)
                quadTo(876f, 544f, 873f, 558f)
                quadTo(850f, 679f, 763f, 764.5f)
                quadTo(676f, 850f, 555f, 873f)
                close()
            }
        }.build()
        return _DonutSmall!!
    }

@Suppress("ObjectPropertyName")
private var _DonutSmall: ImageVector? = null
