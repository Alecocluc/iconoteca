package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Construction: ImageVector
    get() {
        if (_Construction != null) {
            return _Construction!!
        }
        _Construction = ImageVector.Builder(
            name = "Construction",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(768f, 840f)
                lineTo(517f, 589f)
                lineTo(574f, 532f)
                lineTo(825f, 783f)
                lineTo(768f, 840f)
                close()
                moveTo(187f, 840f)
                lineTo(130f, 783f)
                lineTo(420f, 493f)
                lineTo(313f, 386f)
                lineTo(290f, 409f)
                lineTo(246f, 365f)
                lineTo(246f, 450f)
                lineTo(222f, 474f)
                lineTo(100f, 352f)
                lineTo(124f, 328f)
                lineTo(210f, 328f)
                lineTo(162f, 280f)
                lineTo(293f, 149f)
                quadTo(310f, 132f, 330f, 126f)
                quadTo(350f, 120f, 374f, 120f)
                quadTo(398f, 120f, 418f, 128.5f)
                quadTo(438f, 137f, 455f, 154f)
                lineTo(348f, 261f)
                lineTo(396f, 309f)
                lineTo(372f, 333f)
                lineTo(476f, 437f)
                lineTo(598f, 315f)
                quadTo(590f, 302f, 585.5f, 285f)
                quadTo(581f, 268f, 581f, 249f)
                quadTo(581f, 196f, 619.5f, 157.5f)
                quadTo(658f, 119f, 711f, 119f)
                quadTo(726f, 119f, 736.5f, 122f)
                quadTo(747f, 125f, 754f, 130f)
                lineTo(669f, 215f)
                lineTo(744f, 290f)
                lineTo(829f, 205f)
                quadTo(834f, 213f, 837.5f, 224.5f)
                quadTo(841f, 236f, 841f, 251f)
                quadTo(841f, 304f, 802.5f, 342.5f)
                quadTo(764f, 381f, 711f, 381f)
                quadTo(693f, 381f, 680f, 378.5f)
                quadTo(667f, 376f, 656f, 371f)
                lineTo(187f, 840f)
                close()
            }
        }.build()
        return _Construction!!
    }

@Suppress("ObjectPropertyName")
private var _Construction: ImageVector? = null
