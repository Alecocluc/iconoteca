package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SwipeUp: ImageVector
    get() {
        if (_SwipeUp != null) {
            return _SwipeUp!!
        }
        _SwipeUp = ImageVector.Builder(
            name = "SwipeUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(226f, 535f)
                quadTo(179f, 474f, 154.5f, 402f)
                quadTo(130f, 330f, 130f, 253f)
                quadTo(130f, 221f, 134f, 189f)
                quadTo(138f, 157f, 146f, 125f)
                lineTo(72f, 198f)
                lineTo(44f, 170f)
                lineTo(170f, 44f)
                lineTo(296f, 170f)
                lineTo(268f, 198f)
                lineTo(190f, 121f)
                quadTo(182f, 153f, 176f, 186f)
                quadTo(170f, 219f, 170f, 253f)
                quadTo(170f, 322f, 191.5f, 386.5f)
                quadTo(213f, 451f, 255f, 506f)
                lineTo(226f, 535f)
                close()
                moveTo(295f, 706f)
                lineTo(313f, 638f)
                lineTo(454f, 627f)
                lineTo(327f, 280f)
                lineTo(384f, 258f)
                lineTo(538f, 681f)
                lineTo(410f, 693f)
                lineTo(606f, 784f)
                lineTo(879f, 685f)
                lineTo(773f, 394f)
                lineTo(830f, 372f)
                lineTo(955f, 720f)
                lineTo(604f, 849f)
                lineTo(295f, 706f)
                close()
                moveTo(563f, 555f)
                lineTo(495f, 367f)
                lineTo(551f, 347f)
                lineTo(619f, 535f)
                lineTo(563f, 555f)
                close()
                moveTo(681f, 512f)
                lineTo(627f, 362f)
                lineTo(683f, 341f)
                lineTo(738f, 492f)
                lineTo(681f, 512f)
                close()
                moveTo(684f, 617f)
                close()
            }
        }.build()
        return _SwipeUp!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeUp: ImageVector? = null
