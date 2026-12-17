package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.VideoChat: ImageVector
    get() {
        if (_VideoChat != null) {
            return _VideoChat!!
        }
        _VideoChat = ImageVector.Builder(
            name = "VideoChat",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(313f, 551f)
                lineTo(560f, 551f)
                quadTo(574f, 551f, 583.5f, 541f)
                quadTo(593f, 531f, 593f, 517f)
                lineTo(593f, 424f)
                lineTo(667f, 498f)
                quadTo(671f, 502f, 675.5f, 500f)
                quadTo(680f, 498f, 680f, 493f)
                lineTo(680f, 302f)
                quadTo(680f, 297f, 675.5f, 295f)
                quadTo(671f, 293f, 667f, 297f)
                lineTo(593f, 371f)
                lineTo(593f, 277f)
                quadTo(593f, 263f, 583.5f, 253.5f)
                quadTo(574f, 244f, 560f, 244f)
                lineTo(313f, 244f)
                quadTo(299f, 244f, 289.5f, 253.5f)
                quadTo(280f, 263f, 280f, 277f)
                lineTo(280f, 517f)
                quadTo(280f, 531f, 289.5f, 541f)
                quadTo(299f, 551f, 313f, 551f)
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
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(240f, 720f)
                close()
            }
        }.build()
        return _VideoChat!!
    }

@Suppress("ObjectPropertyName")
private var _VideoChat: ImageVector? = null
