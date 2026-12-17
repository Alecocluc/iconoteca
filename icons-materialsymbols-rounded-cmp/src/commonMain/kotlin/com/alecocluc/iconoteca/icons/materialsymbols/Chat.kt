package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Chat: ImageVector
    get() {
        if (_Chat != null) {
            return _Chat!!
        }
        _Chat = ImageVector.Builder(
            name = "Chat",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(270f, 561f)
                lineTo(523f, 561f)
                quadTo(535.75f, 561f, 544.38f, 552.32f)
                quadTo(553f, 543.65f, 553f, 530.82f)
                quadTo(553f, 518f, 544.38f, 509.5f)
                quadTo(535.75f, 501f, 523f, 501f)
                lineTo(270f, 501f)
                quadTo(257.25f, 501f, 248.63f, 509.68f)
                quadTo(240f, 518.35f, 240f, 531.18f)
                quadTo(240f, 544f, 248.63f, 552.5f)
                quadTo(257.25f, 561f, 270f, 561f)
                close()
                moveTo(270f, 431f)
                lineTo(690f, 431f)
                quadTo(702.75f, 431f, 711.38f, 422.32f)
                quadTo(720f, 413.65f, 720f, 400.82f)
                quadTo(720f, 388f, 711.38f, 379.5f)
                quadTo(702.75f, 371f, 690f, 371f)
                lineTo(270f, 371f)
                quadTo(257.25f, 371f, 248.63f, 379.68f)
                quadTo(240f, 388.35f, 240f, 401.18f)
                quadTo(240f, 414f, 248.63f, 422.5f)
                quadTo(257.25f, 431f, 270f, 431f)
                close()
                moveTo(270f, 301f)
                lineTo(690f, 301f)
                quadTo(702.75f, 301f, 711.38f, 292.32f)
                quadTo(720f, 283.65f, 720f, 270.82f)
                quadTo(720f, 258f, 711.38f, 249.5f)
                quadTo(702.75f, 241f, 690f, 241f)
                lineTo(270f, 241f)
                quadTo(257.25f, 241f, 248.63f, 249.68f)
                quadTo(240f, 258.35f, 240f, 271.18f)
                quadTo(240f, 284f, 248.63f, 292.5f)
                quadTo(257.25f, 301f, 270f, 301f)
                close()
            }
        }.build()
        return _Chat!!
    }

@Suppress("ObjectPropertyName")
private var _Chat: ImageVector? = null
