package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MarkChatRead: ImageVector
    get() {
        if (_MarkChatRead != null) {
            return _MarkChatRead!!
        }
        _MarkChatRead = ImageVector.Builder(
            name = "MarkChatRead",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(701f, 715f)
                lineTo(857f, 559f)
                quadTo(866f, 550f, 878f, 550.5f)
                quadTo(890f, 551f, 899.39f, 560f)
                quadTo(908f, 569f, 908f, 581f)
                quadTo(908f, 593f, 899f, 602f)
                lineTo(722f, 779f)
                quadTo(713f, 788f, 701f, 788f)
                quadTo(689f, 788f, 680f, 779f)
                lineTo(588f, 687f)
                quadTo(579f, 678f, 579f, 666f)
                quadTo(579f, 654f, 588f, 645f)
                quadTo(597f, 636f, 609f, 636.5f)
                quadTo(621f, 637f, 630f, 645f)
                lineTo(701f, 715f)
                close()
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
                lineTo(880f, 420f)
                quadTo(880f, 432.75f, 871.32f, 441.37f)
                quadTo(862.65f, 450f, 849.82f, 450f)
                quadTo(837f, 450f, 828.5f, 441.37f)
                quadTo(820f, 432.75f, 820f, 420f)
                lineTo(820f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 740f)
                lineTo(214f, 660f)
                lineTo(460f, 660f)
                quadTo(472.75f, 660f, 481.38f, 668.68f)
                quadTo(490f, 677.35f, 490f, 690.18f)
                quadTo(490f, 703f, 481.38f, 711.5f)
                quadTo(472.75f, 720f, 460f, 720f)
                lineTo(240f, 720f)
                close()
                moveTo(140f, 660f)
                lineTo(140f, 140f)
                lineTo(140f, 660f)
                close()
            }
        }.build()
        return _MarkChatRead!!
    }

@Suppress("ObjectPropertyName")
private var _MarkChatRead: ImageVector? = null
