package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MarkChatRead: ImageVector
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
                quadTo(890f, 551f, 899f, 560f)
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
                quadTo(117f, 843f, 98.5f, 835.5f)
                quadTo(80f, 828f, 80f, 808f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 420f)
                quadTo(880f, 433f, 871.5f, 441.5f)
                quadTo(863f, 450f, 850f, 450f)
                lineTo(550f, 450f)
                quadTo(525f, 450f, 507.5f, 467.5f)
                quadTo(490f, 485f, 490f, 510f)
                lineTo(490f, 690f)
                quadTo(490f, 703f, 481.5f, 711.5f)
                quadTo(473f, 720f, 460f, 720f)
                lineTo(240f, 720f)
                close()
            }
        }.build()
        return _MarkChatRead!!
    }

@Suppress("ObjectPropertyName")
private var _MarkChatRead: ImageVector? = null
