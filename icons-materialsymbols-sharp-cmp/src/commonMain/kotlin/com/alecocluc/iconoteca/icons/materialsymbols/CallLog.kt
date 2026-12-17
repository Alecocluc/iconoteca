package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.CallLog: ImageVector
    get() {
        if (_CallLog != null) {
            return _CallLog!!
        }
        _CallLog = ImageVector.Builder(
            name = "CallLog",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(740f, 880f)
                quadTo(632f, 880f, 515f, 823.5f)
                quadTo(398f, 767f, 296f, 665f)
                quadTo(193f, 563f, 136.5f, 446f)
                quadTo(80f, 329f, 80f, 220f)
                lineTo(80f, 160f)
                lineTo(295f, 160f)
                lineTo(335f, 349f)
                lineTo(218f, 468f)
                quadTo(246f, 513f, 275.5f, 551.5f)
                quadTo(305f, 590f, 337f, 622f)
                quadTo(373f, 658f, 414f, 689.5f)
                quadTo(455f, 721f, 502f, 747f)
                lineTo(619f, 626f)
                lineTo(800f, 665f)
                lineTo(800f, 880f)
                lineTo(740f, 880f)
                close()
                moveTo(189f, 412f)
                lineTo(270f, 330f)
                lineTo(247f, 220f)
                lineTo(140f, 220f)
                quadTo(140f, 258f, 151.5f, 305f)
                quadTo(163f, 352f, 189f, 412f)
                close()
                moveTo(558f, 775f)
                quadTo(599f, 794f, 647f, 806f)
                quadTo(695f, 818f, 740f, 820f)
                lineTo(740f, 713f)
                lineTo(637f, 692f)
                lineTo(558f, 775f)
                close()
                moveTo(189f, 412f)
                close()
                moveTo(558f, 775f)
                close()
                moveTo(500f, 140f)
                lineTo(500f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 140f)
                lineTo(500f, 140f)
                close()
                moveTo(500f, 280f)
                lineTo(500f, 220f)
                lineTo(880f, 220f)
                lineTo(880f, 280f)
                lineTo(500f, 280f)
                close()
                moveTo(500f, 420f)
                lineTo(500f, 360f)
                lineTo(880f, 360f)
                lineTo(880f, 420f)
                lineTo(500f, 420f)
                close()
            }
        }.build()
        return _CallLog!!
    }

@Suppress("ObjectPropertyName")
private var _CallLog: ImageVector? = null
