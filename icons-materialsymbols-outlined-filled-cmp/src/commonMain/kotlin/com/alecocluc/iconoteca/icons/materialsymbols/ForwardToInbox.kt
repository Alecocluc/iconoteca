package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ForwardToInbox: ImageVector
    get() {
        if (_ForwardToInbox != null) {
            return _ForwardToInbox!!
        }
        _ForwardToInbox = ImageVector.Builder(
            name = "ForwardToInbox",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(774f, 916f)
                lineTo(732f, 874f)
                lineTo(805f, 800f)
                lineTo(590f, 800f)
                lineTo(590f, 740f)
                lineTo(805f, 740f)
                lineTo(731f, 666f)
                lineTo(774f, 624f)
                lineTo(920f, 770f)
                lineTo(774f, 916f)
                close()
                moveTo(140f, 800f)
                quadTo(115f, 800f, 97.5f, 782.5f)
                quadTo(80f, 765f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 195f, 97.5f, 177.5f)
                quadTo(115f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(845f, 160f, 862.5f, 177.5f)
                quadTo(880f, 195f, 880f, 220f)
                lineTo(880f, 554f)
                quadTo(855f, 542f, 828.5f, 536f)
                quadTo(802f, 530f, 774f, 530f)
                quadTo(672f, 530f, 601f, 601f)
                quadTo(530f, 672f, 530f, 774f)
                lineTo(530f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(480f, 497f)
                lineTo(820f, 280f)
                lineTo(820f, 220f)
                lineTo(480f, 433f)
                lineTo(140f, 220f)
                lineTo(140f, 280f)
                lineTo(480f, 497f)
                close()
            }
        }.build()
        return _ForwardToInbox!!
    }

@Suppress("ObjectPropertyName")
private var _ForwardToInbox: ImageVector? = null
