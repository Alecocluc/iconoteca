package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ImportContacts: ImageVector
    get() {
        if (_ImportContacts != null) {
            return _ImportContacts!!
        }
        _ImportContacts = ImageVector.Builder(
            name = "ImportContacts",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 660f)
                quadTo(302f, 660f, 352.5f, 672.5f)
                quadTo(403f, 685f, 452f, 710f)
                lineTo(452f, 283f)
                quadTo(407f, 253f, 354.5f, 236.5f)
                quadTo(302f, 220f, 248f, 220f)
                quadTo(210f, 220f, 173.5f, 229.5f)
                quadTo(137f, 239f, 100f, 253f)
                lineTo(100f, 687f)
                quadTo(131f, 673f, 170.5f, 666.5f)
                quadTo(210f, 660f, 248f, 660f)
                close()
                moveTo(512f, 710f)
                quadTo(562f, 685f, 610f, 672.5f)
                quadTo(658f, 660f, 712f, 660f)
                quadTo(750f, 660f, 790.5f, 666f)
                quadTo(831f, 672f, 860f, 682f)
                lineTo(860f, 253f)
                quadTo(826f, 236f, 788f, 228f)
                quadTo(750f, 220f, 712f, 220f)
                quadTo(658f, 220f, 607.5f, 236.5f)
                quadTo(557f, 253f, 512f, 283f)
                lineTo(512f, 710f)
                close()
                moveTo(482f, 800f)
                quadTo(431f, 762f, 371f, 741.5f)
                quadTo(311f, 721f, 248f, 721f)
                quadTo(196f, 721f, 135.5f, 741.5f)
                quadTo(75f, 762f, 40f, 784f)
                lineTo(40f, 212f)
                quadTo(82f, 188f, 138f, 174f)
                quadTo(194f, 160f, 248f, 160f)
                quadTo(311f, 160f, 370.5f, 177f)
                quadTo(430f, 194f, 482f, 229f)
                quadTo(533f, 194f, 591.5f, 177f)
                quadTo(650f, 160f, 712f, 160f)
                quadTo(766f, 160f, 822f, 174.5f)
                quadTo(878f, 189f, 920f, 212f)
                lineTo(920f, 784f)
                quadTo(886f, 761f, 825f, 741f)
                quadTo(764f, 721f, 712f, 721f)
                quadTo(649f, 721f, 591f, 742f)
                quadTo(533f, 763f, 482f, 800f)
                close()
                moveTo(276f, 465f)
                close()
            }
        }.build()
        return _ImportContacts!!
    }

@Suppress("ObjectPropertyName")
private var _ImportContacts: ImageVector? = null
