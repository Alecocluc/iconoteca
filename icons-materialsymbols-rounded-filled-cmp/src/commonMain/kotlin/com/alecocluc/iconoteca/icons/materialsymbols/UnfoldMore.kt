package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.UnfoldMore: ImageVector
    get() {
        if (_UnfoldMore != null) {
            return _UnfoldMore!!
        }
        _UnfoldMore = ImageVector.Builder(
            name = "UnfoldMore",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 752f)
                lineTo(594f, 638f)
                quadTo(603.13f, 629f, 616.07f, 629f)
                quadTo(629f, 629f, 638f, 638.1f)
                quadTo(647f, 647.21f, 647f, 660.1f)
                quadTo(647f, 673f, 638f, 682f)
                lineTo(501f, 819f)
                quadTo(496f, 824f, 490.87f, 826f)
                quadTo(485.73f, 828f, 479.87f, 828f)
                quadTo(474f, 828f, 469f, 826f)
                quadTo(464f, 824f, 459f, 819f)
                lineTo(322f, 682f)
                quadTo(313f, 672.87f, 313f, 659.93f)
                quadTo(313f, 647f, 322.1f, 638f)
                quadTo(331.21f, 629f, 344.1f, 629f)
                quadTo(357f, 629f, 366f, 638f)
                lineTo(480f, 752f)
                close()
                moveTo(480f, 212f)
                lineTo(366f, 326f)
                quadTo(356.87f, 335f, 343.93f, 335f)
                quadTo(331f, 335f, 322f, 325.9f)
                quadTo(313f, 316.79f, 313f, 303.9f)
                quadTo(313f, 291f, 322f, 282f)
                lineTo(459f, 145f)
                quadTo(464f, 140f, 469.13f, 138f)
                quadTo(474.27f, 136f, 480.13f, 136f)
                quadTo(486f, 136f, 491f, 138f)
                quadTo(496f, 140f, 501f, 145f)
                lineTo(638f, 282f)
                quadTo(647f, 291.13f, 647f, 304.07f)
                quadTo(647f, 317f, 637.9f, 326f)
                quadTo(628.79f, 335f, 615.9f, 335f)
                quadTo(603f, 335f, 594f, 326f)
                lineTo(480f, 212f)
                close()
            }
        }.build()
        return _UnfoldMore!!
    }

@Suppress("ObjectPropertyName")
private var _UnfoldMore: ImageVector? = null
