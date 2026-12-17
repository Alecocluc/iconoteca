package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Handshake: ImageVector
    get() {
        if (_Handshake != null) {
            return _Handshake!!
        }
        _Handshake = ImageVector.Builder(
            name = "Handshake",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(474f, 920f)
                lineTo(93f, 539f)
                lineTo(396f, 236f)
                lineTo(542f, 382f)
                lineTo(584f, 340f)
                lineTo(344f, 100f)
                lineTo(41f, 403f)
                lineTo(114f, 476f)
                lineTo(72f, 518f)
                lineTo(-44f, 402f)
                lineTo(343f, 15f)
                lineTo(467f, 139f)
                lineTo(591f, 15f)
                lineTo(985f, 409f)
                lineTo(474f, 920f)
                close()
                moveTo(475f, 836f)
                lineTo(900f, 409f)
                lineTo(591f, 100f)
                lineTo(510f, 181f)
                lineTo(669f, 340f)
                lineTo(542f, 467f)
                lineTo(396f, 321f)
                lineTo(178f, 539f)
                lineTo(220f, 581f)
                lineTo(383f, 418f)
                lineTo(426f, 461f)
                lineTo(263f, 624f)
                lineTo(306f, 667f)
                lineTo(469f, 504f)
                lineTo(511f, 546f)
                lineTo(348f, 709f)
                lineTo(389f, 750f)
                lineTo(552f, 587f)
                lineTo(595f, 630f)
                lineTo(432f, 793f)
                lineTo(475f, 836f)
                close()
                moveTo(362f, 309f)
                close()
            }
        }.build()
        return _Handshake!!
    }

@Suppress("ObjectPropertyName")
private var _Handshake: ImageVector? = null
