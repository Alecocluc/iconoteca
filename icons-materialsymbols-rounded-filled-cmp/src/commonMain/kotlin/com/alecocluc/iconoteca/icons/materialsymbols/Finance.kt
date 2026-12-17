package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Finance: ImageVector
    get() {
        if (_Finance != null) {
            return _Finance!!
        }
        _Finance = ImageVector.Builder(
            name = "Finance",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 150f)
                quadTo(120f, 137.25f, 128.68f, 128.62f)
                quadTo(137.35f, 120f, 150.18f, 120f)
                quadTo(163f, 120f, 171.5f, 128.62f)
                quadTo(180f, 137.25f, 180f, 150f)
                lineTo(180f, 780f)
                lineTo(810f, 780f)
                quadTo(822.75f, 780f, 831.38f, 788.68f)
                quadTo(840f, 797.35f, 840f, 810.18f)
                quadTo(840f, 823f, 831.38f, 831.5f)
                quadTo(822.75f, 840f, 810f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(284.66f, 705f)
                quadTo(272f, 705f, 263.5f, 696.37f)
                quadTo(255f, 687.75f, 255f, 675f)
                lineTo(255f, 401f)
                quadTo(255f, 388.25f, 263.56f, 379.62f)
                quadTo(272.12f, 371f, 284.78f, 371f)
                lineTo(344.34f, 371f)
                quadTo(357f, 371f, 365.5f, 379.62f)
                quadTo(374f, 388.25f, 374f, 401f)
                lineTo(374f, 675f)
                quadTo(374f, 687.75f, 365.44f, 696.37f)
                quadTo(356.88f, 705f, 344.22f, 705f)
                lineTo(284.66f, 705f)
                close()
                moveTo(482.66f, 705f)
                quadTo(470f, 705f, 461.5f, 696.37f)
                quadTo(453f, 687.75f, 453f, 675f)
                lineTo(453f, 195f)
                quadTo(453f, 182.25f, 461.56f, 173.62f)
                quadTo(470.12f, 165f, 482.78f, 165f)
                lineTo(542.34f, 165f)
                quadTo(555f, 165f, 563.5f, 173.62f)
                quadTo(572f, 182.25f, 572f, 195f)
                lineTo(572f, 675f)
                quadTo(572f, 687.75f, 563.44f, 696.37f)
                quadTo(554.88f, 705f, 542.22f, 705f)
                lineTo(482.66f, 705f)
                close()
                moveTo(676.66f, 705f)
                quadTo(664f, 705f, 655.5f, 696.37f)
                quadTo(647f, 687.75f, 647f, 675f)
                lineTo(647f, 565f)
                quadTo(647f, 552.25f, 655.56f, 543.62f)
                quadTo(664.12f, 535f, 676.78f, 535f)
                lineTo(736.34f, 535f)
                quadTo(749f, 535f, 757.5f, 543.62f)
                quadTo(766f, 552.25f, 766f, 565f)
                lineTo(766f, 675f)
                quadTo(766f, 687.75f, 757.44f, 696.37f)
                quadTo(748.88f, 705f, 736.22f, 705f)
                lineTo(676.66f, 705f)
                close()
            }
        }.build()
        return _Finance!!
    }

@Suppress("ObjectPropertyName")
private var _Finance: ImageVector? = null
