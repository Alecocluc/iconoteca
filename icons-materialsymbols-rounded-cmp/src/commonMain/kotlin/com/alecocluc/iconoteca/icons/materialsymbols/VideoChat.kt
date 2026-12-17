package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.VideoChat: ImageVector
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
                quadTo(574.03f, 551f, 583.51f, 541.23f)
                quadTo(593f, 531.45f, 593f, 517f)
                lineTo(593f, 424f)
                lineTo(667f, 498f)
                quadTo(671f, 502f, 675.5f, 500.12f)
                quadTo(680f, 498.25f, 680f, 493f)
                lineTo(680f, 302f)
                quadTo(680f, 296.75f, 675.5f, 294.87f)
                quadTo(671f, 293f, 667f, 297f)
                lineTo(593f, 371f)
                lineTo(593f, 277f)
                quadTo(593f, 262.97f, 583.51f, 253.49f)
                quadTo(574.03f, 244f, 560f, 244f)
                lineTo(313f, 244f)
                quadTo(298.98f, 244f, 289.49f, 253.49f)
                quadTo(280f, 262.97f, 280f, 277f)
                lineTo(280f, 517f)
                quadTo(280f, 531.45f, 289.49f, 541.23f)
                quadTo(298.98f, 551f, 313f, 551f)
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
            }
        }.build()
        return _VideoChat!!
    }

@Suppress("ObjectPropertyName")
private var _VideoChat: ImageVector? = null
