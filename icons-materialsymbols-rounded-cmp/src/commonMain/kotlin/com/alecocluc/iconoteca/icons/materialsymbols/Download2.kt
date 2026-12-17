package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Download2: ImageVector
    get() {
        if (_Download2 != null) {
            return _Download2!!
        }
        _Download2 = ImageVector.Builder(
            name = "Download2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(190f, 880f)
                quadTo(177.25f, 880f, 168.63f, 871.32f)
                quadTo(160f, 862.65f, 160f, 849.82f)
                quadTo(160f, 837f, 168.63f, 828.5f)
                quadTo(177.25f, 820f, 190f, 820f)
                lineTo(770f, 820f)
                quadTo(782.75f, 820f, 791.38f, 828.68f)
                quadTo(800f, 837.35f, 800f, 850.18f)
                quadTo(800f, 863f, 791.38f, 871.5f)
                quadTo(782.75f, 880f, 770f, 880f)
                lineTo(190f, 880f)
                close()
                moveTo(466f, 698.5f)
                quadTo(460f, 696f, 455f, 690f)
                lineTo(237f, 408f)
                quadTo(226f, 393f, 233.5f, 376.5f)
                quadTo(241f, 360f, 260f, 360f)
                lineTo(359f, 360f)
                lineTo(359f, 110f)
                quadTo(359f, 97.25f, 367.63f, 88.62f)
                quadTo(376.25f, 80f, 389f, 80f)
                lineTo(569f, 80f)
                quadTo(581.75f, 80f, 590.38f, 88.62f)
                quadTo(599f, 97.25f, 599f, 110f)
                lineTo(599f, 360f)
                lineTo(699f, 360f)
                quadTo(718f, 360f, 725.5f, 376.5f)
                quadTo(733f, 393f, 722f, 408f)
                lineTo(503f, 690f)
                quadTo(498f, 696f, 492f, 698.5f)
                quadTo(486f, 701f, 479f, 701f)
                quadTo(472f, 701f, 466f, 698.5f)
                close()
                moveTo(479f, 622f)
                lineTo(623f, 437f)
                lineTo(539f, 437f)
                lineTo(539f, 140f)
                lineTo(419f, 140f)
                lineTo(419f, 437f)
                lineTo(335f, 437f)
                lineTo(479f, 622f)
                close()
                moveTo(479f, 437f)
                close()
            }
        }.build()
        return _Download2!!
    }

@Suppress("ObjectPropertyName")
private var _Download2: ImageVector? = null
