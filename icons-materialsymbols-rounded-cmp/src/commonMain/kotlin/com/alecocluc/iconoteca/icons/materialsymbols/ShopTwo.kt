package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ShopTwo: ImageVector
    get() {
        if (_ShopTwo != null) {
            return _ShopTwo!!
        }
        _ShopTwo = ImageVector.Builder(
            name = "ShopTwo",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(100f, 880f)
                quadTo(76f, 880f, 58f, 862f)
                quadTo(40f, 844f, 40f, 820f)
                lineTo(40f, 391f)
                quadTo(40f, 378.25f, 48.68f, 369.62f)
                quadTo(57.35f, 361f, 70.18f, 361f)
                quadTo(83f, 361f, 91.5f, 369.62f)
                quadTo(100f, 378.25f, 100f, 391f)
                lineTo(100f, 820f)
                lineTo(679f, 820f)
                quadTo(691.75f, 820f, 700.38f, 828.68f)
                quadTo(709f, 837.35f, 709f, 850.18f)
                quadTo(709f, 863f, 700.38f, 871.5f)
                quadTo(691.75f, 880f, 679f, 880f)
                lineTo(100f, 880f)
                close()
                moveTo(220f, 760f)
                quadTo(196f, 760f, 178f, 742f)
                quadTo(160f, 724f, 160f, 700f)
                lineTo(160f, 212f)
                quadTo(160f, 199.25f, 168.63f, 190.62f)
                quadTo(177.25f, 182f, 190f, 182f)
                lineTo(402f, 182f)
                lineTo(402f, 100f)
                quadTo(402f, 76f, 420f, 58f)
                quadTo(438f, 40f, 462f, 40f)
                lineTo(618f, 40f)
                quadTo(642f, 40f, 660f, 58f)
                quadTo(678f, 76f, 678f, 100f)
                lineTo(678f, 182f)
                lineTo(890f, 182f)
                quadTo(902.75f, 182f, 911.38f, 190.62f)
                quadTo(920f, 199.25f, 920f, 212f)
                lineTo(920f, 700f)
                quadTo(920f, 724f, 902f, 742f)
                quadTo(884f, 760f, 860f, 760f)
                lineTo(220f, 760f)
                close()
                moveTo(220f, 700f)
                lineTo(860f, 700f)
                lineTo(860f, 242f)
                lineTo(220f, 242f)
                lineTo(220f, 700f)
                close()
                moveTo(462f, 182f)
                lineTo(618f, 182f)
                lineTo(618f, 100f)
                lineTo(462f, 100f)
                lineTo(462f, 182f)
                close()
                moveTo(220f, 700f)
                lineTo(220f, 242f)
                lineTo(220f, 700f)
                close()
                moveTo(450f, 576f)
                quadTo(450f, 585f, 457.5f, 589.5f)
                quadTo(465f, 594f, 473f, 589f)
                lineTo(630f, 488f)
                quadTo(637f, 483.5f, 637f, 475.25f)
                quadTo(637f, 467f, 630f, 462f)
                lineTo(473f, 361f)
                quadTo(465f, 356f, 457.5f, 360.5f)
                quadTo(450f, 365f, 450f, 374f)
                lineTo(450f, 576f)
                close()
            }
        }.build()
        return _ShopTwo!!
    }

@Suppress("ObjectPropertyName")
private var _ShopTwo: ImageVector? = null
