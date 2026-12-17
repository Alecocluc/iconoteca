package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Sms: ImageVector
    get() {
        if (_Sms != null) {
            return _Sms!!
        }
        _Sms = ImageVector.Builder(
            name = "Sms",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 720f)
                lineTo(131f, 829f)
                quadTo(117f, 843f, 98.5f, 835.34f)
                quadTo(80f, 827.69f, 80f, 808f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(240f, 720f)
                close()
                moveTo(214f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 740f)
                lineTo(214f, 660f)
                close()
                moveTo(140f, 660f)
                lineTo(140f, 140f)
                lineTo(140f, 660f)
                close()
                moveTo(334.5f, 425.5f)
                quadTo(346f, 414f, 346f, 397f)
                quadTo(346f, 380f, 334.5f, 368.5f)
                quadTo(323f, 357f, 306f, 357f)
                quadTo(289f, 357f, 277.5f, 368.5f)
                quadTo(266f, 380f, 266f, 397f)
                quadTo(266f, 414f, 277.5f, 425.5f)
                quadTo(289f, 437f, 306f, 437f)
                quadTo(323f, 437f, 334.5f, 425.5f)
                close()
                moveTo(511.5f, 425.5f)
                quadTo(523f, 414f, 523f, 397f)
                quadTo(523f, 380f, 511.5f, 368.5f)
                quadTo(500f, 357f, 483f, 357f)
                quadTo(466f, 357f, 454.5f, 368.5f)
                quadTo(443f, 380f, 443f, 397f)
                quadTo(443f, 414f, 454.5f, 425.5f)
                quadTo(466f, 437f, 483f, 437f)
                quadTo(500f, 437f, 511.5f, 425.5f)
                close()
                moveTo(681.5f, 425.5f)
                quadTo(693f, 414f, 693f, 397f)
                quadTo(693f, 380f, 681.5f, 368.5f)
                quadTo(670f, 357f, 653f, 357f)
                quadTo(636f, 357f, 624.5f, 368.5f)
                quadTo(613f, 380f, 613f, 397f)
                quadTo(613f, 414f, 624.5f, 425.5f)
                quadTo(636f, 437f, 653f, 437f)
                quadTo(670f, 437f, 681.5f, 425.5f)
                close()
            }
        }.build()
        return _Sms!!
    }

@Suppress("ObjectPropertyName")
private var _Sms: ImageVector? = null
