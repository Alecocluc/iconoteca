package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Loyalty: ImageVector
    get() {
        if (_Loyalty != null) {
            return _Loyalty!!
        }
        _Loyalty = ImageVector.Builder(
            name = "Loyalty",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(515f, 906f)
                lineTo(80f, 470f)
                lineTo(80f, 80f)
                lineTo(472f, 80f)
                lineTo(905f, 513f)
                lineTo(515f, 906f)
                close()
                moveTo(516f, 822f)
                lineTo(822f, 515f)
                lineTo(447f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 444f)
                lineTo(516f, 822f)
                close()
                moveTo(245f, 296f)
                quadTo(266f, 296f, 281.5f, 280.5f)
                quadTo(297f, 265f, 297f, 244f)
                quadTo(297f, 223f, 281.5f, 207.5f)
                quadTo(266f, 192f, 245f, 192f)
                quadTo(224f, 192f, 208.5f, 207.5f)
                quadTo(193f, 223f, 193f, 244f)
                quadTo(193f, 265f, 208.5f, 280.5f)
                quadTo(224f, 296f, 245f, 296f)
                close()
                moveTo(481f, 481f)
                close()
                moveTo(523.5f, 697f)
                lineTo(663.04f, 557f)
                quadTo(674f, 546f, 679f, 532.6f)
                quadTo(684f, 519.19f, 684f, 504f)
                quadTo(684f, 472.07f, 661.46f, 449.54f)
                quadTo(638.93f, 427f, 607f, 427f)
                quadTo(586.64f, 427f, 566.82f, 440f)
                quadTo(547f, 453f, 523f, 482f)
                quadTo(499f, 453f, 479.71f, 440f)
                quadTo(460.42f, 427f, 440f, 427f)
                quadTo(408.07f, 427f, 385.54f, 449.54f)
                quadTo(363f, 472.07f, 363f, 504f)
                quadTo(363f, 519.19f, 368f, 532.6f)
                quadTo(373f, 546f, 383.96f, 557f)
                lineTo(523.5f, 697f)
                close()
            }
        }.build()
        return _Loyalty!!
    }

@Suppress("ObjectPropertyName")
private var _Loyalty: ImageVector? = null
