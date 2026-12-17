package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.InteractiveSpace: ImageVector
    get() {
        if (_InteractiveSpace != null) {
            return _InteractiveSpace!!
        }
        _InteractiveSpace = ImageVector.Builder(
            name = "InteractiveSpace",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 560f)
                quadTo(116f, 560f, 98f, 542f)
                quadTo(80f, 524f, 80f, 500f)
                lineTo(80f, 100f)
                quadTo(80f, 76f, 98f, 58f)
                quadTo(116f, 40f, 140f, 40f)
                lineTo(820f, 40f)
                quadTo(844f, 40f, 862f, 58f)
                quadTo(880f, 76f, 880f, 100f)
                lineTo(880f, 500f)
                quadTo(880f, 524f, 862f, 542f)
                quadTo(844f, 560f, 820f, 560f)
                lineTo(671f, 560f)
                quadTo(676f, 546f, 678f, 531f)
                quadTo(680f, 516f, 680f, 500f)
                quadTo(680f, 417f, 621.5f, 358.5f)
                quadTo(563f, 300f, 480f, 300f)
                quadTo(397f, 300f, 338.5f, 358.5f)
                quadTo(280f, 417f, 280f, 500f)
                quadTo(280f, 516f, 282f, 531f)
                quadTo(284f, 546f, 289f, 560f)
                lineTo(140f, 560f)
                close()
                moveTo(281f, 335f)
                lineTo(356f, 260f)
                lineTo(281f, 185f)
                lineTo(206f, 260f)
                lineTo(281f, 335f)
                close()
                moveTo(660f, 275f)
                quadTo(683f, 275f, 699f, 259f)
                quadTo(715f, 243f, 715f, 220f)
                quadTo(715f, 197f, 699f, 181f)
                quadTo(683f, 165f, 660f, 165f)
                quadTo(637f, 165f, 621f, 181f)
                quadTo(605f, 197f, 605f, 220f)
                quadTo(605f, 243f, 621f, 259f)
                quadTo(637f, 275f, 660f, 275f)
                close()
                moveTo(200f, 920f)
                lineTo(200f, 836f)
                quadTo(200f, 801f, 219.5f, 771f)
                quadTo(239f, 741f, 271f, 726f)
                quadTo(320f, 703f, 373f, 691.5f)
                quadTo(426f, 680f, 480f, 680f)
                quadTo(534f, 680f, 587f, 691.5f)
                quadTo(640f, 703f, 689f, 726f)
                quadTo(721f, 741f, 740.5f, 771f)
                quadTo(760f, 801f, 760f, 836f)
                lineTo(760f, 920f)
                lineTo(200f, 920f)
                close()
                moveTo(381f, 599f)
                quadTo(340f, 558f, 340f, 500f)
                quadTo(340f, 442f, 381f, 401f)
                quadTo(422f, 360f, 480f, 360f)
                quadTo(538f, 360f, 579f, 401f)
                quadTo(620f, 442f, 620f, 500f)
                quadTo(620f, 558f, 579f, 599f)
                quadTo(538f, 640f, 480f, 640f)
                quadTo(422f, 640f, 381f, 599f)
                close()
            }
        }.build()
        return _InteractiveSpace!!
    }

@Suppress("ObjectPropertyName")
private var _InteractiveSpace: ImageVector? = null
