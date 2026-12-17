package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ChairUmbrella: ImageVector
    get() {
        if (_ChairUmbrella != null) {
            return _ChairUmbrella!!
        }
        _ChairUmbrella = ImageVector.Builder(
            name = "ChairUmbrella",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(508f, 840f)
                lineTo(508f, 393f)
                quadTo(493f, 371f, 468f, 358f)
                quadTo(443f, 345f, 413.5f, 345f)
                quadTo(384f, 345f, 359f, 359.5f)
                quadTo(334f, 374f, 318f, 397f)
                lineTo(260f, 397f)
                quadTo(260f, 282f, 340.92f, 201f)
                quadTo(421.84f, 120f, 538f, 120f)
                quadTo(654.58f, 120f, 735.79f, 201f)
                quadTo(817f, 282f, 817f, 397f)
                lineTo(759f, 397f)
                quadTo(743f, 374f, 718.15f, 359.5f)
                quadTo(693.3f, 345f, 663f, 345f)
                quadTo(634f, 345f, 609f, 358f)
                quadTo(584f, 371f, 568f, 394f)
                lineTo(568f, 840f)
                lineTo(508f, 840f)
                close()
                moveTo(648f, 840f)
                lineTo(648f, 604f)
                lineTo(880f, 604f)
                lineTo(880f, 840f)
                lineTo(820f, 840f)
                lineTo(820f, 664f)
                lineTo(708f, 664f)
                lineTo(708f, 840f)
                lineTo(648f, 840f)
                close()
                moveTo(160f, 840f)
                lineTo(160f, 724f)
                lineTo(119f, 724f)
                lineTo(80f, 287f)
                lineTo(140f, 287f)
                lineTo(169.73f, 604f)
                lineTo(427f, 604f)
                lineTo(427f, 724f)
                lineTo(386f, 724f)
                lineTo(386f, 840f)
                lineTo(346f, 840f)
                lineTo(346f, 724f)
                lineTo(200f, 724f)
                lineTo(200f, 840f)
                lineTo(160f, 840f)
                close()
            }
        }.build()
        return _ChairUmbrella!!
    }

@Suppress("ObjectPropertyName")
private var _ChairUmbrella: ImageVector? = null
