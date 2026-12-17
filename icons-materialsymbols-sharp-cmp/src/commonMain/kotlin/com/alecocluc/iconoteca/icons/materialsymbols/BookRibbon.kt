package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.BookRibbon: ImageVector
    get() {
        if (_BookRibbon != null) {
            return _BookRibbon!!
        }
        _BookRibbon = ImageVector.Builder(
            name = "BookRibbon",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(612f, 573f)
                lineTo(612f, 130f)
                lineTo(760f, 80f)
                lineTo(760f, 525f)
                lineTo(612f, 573f)
                close()
                moveTo(248f, 660f)
                quadTo(302f, 660f, 353f, 673f)
                quadTo(404f, 686f, 452f, 710f)
                lineTo(452f, 283f)
                quadTo(407f, 252f, 355f, 236f)
                quadTo(303f, 220f, 248f, 220f)
                quadTo(210f, 220f, 173f, 229.5f)
                quadTo(136f, 239f, 100f, 253f)
                lineTo(100f, 687f)
                quadTo(135f, 672f, 172.5f, 666f)
                quadTo(210f, 660f, 248f, 660f)
                close()
                moveTo(860f, 682f)
                lineTo(860f, 186f)
                quadTo(876f, 191f, 891f, 197.5f)
                quadTo(906f, 204f, 920f, 212f)
                lineTo(920f, 784f)
                quadTo(874f, 752f, 821f, 736.5f)
                quadTo(768f, 721f, 712f, 721f)
                quadTo(649f, 721f, 591f, 742f)
                quadTo(533f, 763f, 482f, 800f)
                quadTo(431f, 762f, 371f, 741.5f)
                quadTo(311f, 721f, 248f, 721f)
                quadTo(192f, 721f, 140f, 738f)
                quadTo(88f, 755f, 40f, 784f)
                lineTo(40f, 212f)
                quadTo(88f, 185f, 140.5f, 172.5f)
                quadTo(193f, 160f, 248f, 160f)
                quadTo(320f, 160f, 386f, 185f)
                quadTo(452f, 210f, 512f, 249f)
                lineTo(512f, 710f)
                quadTo(559f, 687f, 609f, 673.5f)
                quadTo(659f, 660f, 712f, 660f)
                quadTo(750f, 660f, 787f, 665f)
                quadTo(824f, 670f, 860f, 682f)
                close()
                moveTo(276f, 465f)
                close()
            }
        }.build()
        return _BookRibbon!!
    }

@Suppress("ObjectPropertyName")
private var _BookRibbon: ImageVector? = null
