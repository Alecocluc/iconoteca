package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BookRibbon: ImageVector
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
                moveTo(452f, 710f)
                lineTo(452f, 283f)
                quadTo(407f, 253f, 354.38f, 236.5f)
                quadTo(301.76f, 220f, 248f, 220f)
                quadTo(210f, 220f, 173.5f, 229.5f)
                quadTo(137f, 239f, 100f, 253f)
                lineTo(100f, 687f)
                quadTo(131f, 673f, 170.5f, 666.5f)
                quadTo(210f, 660f, 248f, 660f)
                quadTo(301.57f, 660f, 352.28f, 672.5f)
                quadTo(403f, 685f, 452f, 710f)
                close()
                moveTo(482f, 800f)
                quadTo(431f, 762f, 371f, 741.5f)
                quadTo(311f, 721f, 248f, 721f)
                quadTo(211.46f, 721f, 176.23f, 730f)
                quadTo(141f, 739f, 106f, 752f)
                quadTo(82.9f, 763f, 61.45f, 749f)
                quadTo(40f, 735f, 40f, 709f)
                lineTo(40f, 246f)
                quadTo(40f, 231f, 47f, 218.5f)
                quadTo(54f, 206f, 68f, 199f)
                quadTo(110f, 179f, 155.39f, 169.5f)
                quadTo(200.79f, 160f, 248f, 160f)
                quadTo(323f, 160f, 378.5f, 179.5f)
                quadTo(434f, 199f, 494f, 237f)
                quadTo(502f, 242f, 507f, 250.5f)
                quadTo(512f, 259f, 512f, 270f)
                lineTo(512f, 710f)
                quadTo(562f, 685f, 610f, 672.5f)
                quadTo(658f, 660f, 712f, 660f)
                quadTo(750f, 660f, 790.5f, 666f)
                quadTo(831f, 672f, 860f, 682f)
                lineTo(860f, 186f)
                quadTo(867.84f, 188.65f, 875.42f, 191.82f)
                quadTo(883f, 195f, 891f, 199f)
                quadTo(905f, 206f, 912.5f, 218.5f)
                quadTo(920f, 231f, 920f, 246f)
                lineTo(920f, 709f)
                quadTo(920f, 736.89f, 897.5f, 751.45f)
                quadTo(875f, 766f, 853f, 752f)
                quadTo(819f, 738f, 783.77f, 729.5f)
                quadTo(748.54f, 721f, 712f, 721f)
                quadTo(649f, 721f, 591f, 742f)
                quadTo(533f, 763f, 482f, 800f)
                close()
                moveTo(612f, 573f)
                lineTo(612f, 130f)
                lineTo(760f, 80f)
                lineTo(760f, 525f)
                lineTo(612f, 573f)
                close()
                moveTo(276f, 465f)
                close()
            }
        }.build()
        return _BookRibbon!!
    }

@Suppress("ObjectPropertyName")
private var _BookRibbon: ImageVector? = null
