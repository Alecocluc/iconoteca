package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.WindPower: ImageVector
    get() {
        if (_WindPower != null) {
            return _WindPower!!
        }
        _WindPower = ImageVector.Builder(
            name = "WindPower",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(430f, 920f)
                lineTo(430f, 860f)
                lineTo(490f, 860f)
                lineTo(490f, 614f)
                quadTo(497f, 616f, 504.42f, 617.5f)
                quadTo(511.84f, 619f, 520f, 619f)
                quadTo(562f, 619f, 590.5f, 590.5f)
                quadTo(619f, 562f, 619f, 520f)
                lineTo(619f, 511f)
                lineTo(780f, 550f)
                lineTo(922f, 804f)
                lineTo(809f, 917f)
                lineTo(550f, 658f)
                lineTo(550f, 860f)
                lineTo(610f, 860f)
                lineTo(610f, 920f)
                lineTo(430f, 920f)
                close()
                moveTo(120f, 830f)
                lineTo(120f, 770f)
                lineTo(320f, 770f)
                lineTo(320f, 830f)
                lineTo(120f, 830f)
                close()
                moveTo(40f, 600f)
                lineTo(40f, 440f)
                lineTo(461f, 440f)
                quadTo(442f, 454f, 431.5f, 474.5f)
                quadTo(421f, 495f, 421f, 520f)
                quadTo(421f, 543f, 430f, 562f)
                quadTo(439f, 581f, 455f, 595f)
                lineTo(322f, 680f)
                lineTo(40f, 600f)
                close()
                moveTo(520.12f, 590f)
                quadTo(491f, 590f, 470.5f, 569.62f)
                quadTo(450f, 549.24f, 450f, 520.12f)
                quadTo(450f, 491f, 470.38f, 470.5f)
                quadTo(490.76f, 450f, 519.88f, 450f)
                quadTo(549f, 450f, 569.5f, 470.38f)
                quadTo(590f, 490.76f, 590f, 519.88f)
                quadTo(590f, 549f, 569.62f, 569.5f)
                quadTo(549.24f, 590f, 520.12f, 590f)
                close()
                moveTo(612f, 482f)
                quadTo(601f, 455f, 576.5f, 438f)
                quadTo(552f, 421f, 520f, 421f)
                quadTo(509f, 421f, 499f, 423f)
                quadTo(489f, 425f, 480f, 429f)
                lineTo(480f, 236f)
                lineTo(693f, 37f)
                lineTo(829f, 122f)
                lineTo(612f, 482f)
                close()
                moveTo(40f, 350f)
                lineTo(40f, 290f)
                lineTo(240f, 290f)
                lineTo(240f, 350f)
                lineTo(40f, 350f)
                close()
                moveTo(160f, 190f)
                lineTo(160f, 130f)
                lineTo(400f, 130f)
                lineTo(400f, 190f)
                lineTo(160f, 190f)
                close()
            }
        }.build()
        return _WindPower!!
    }

@Suppress("ObjectPropertyName")
private var _WindPower: ImageVector? = null
