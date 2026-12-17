package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.TrackpadInput: ImageVector
    get() {
        if (_TrackpadInput != null) {
            return _TrackpadInput!!
        }
        _TrackpadInput = ImageVector.Builder(
            name = "TrackpadInput",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(553f, 880f)
                quadTo(531.12f, 880f, 511.06f, 872f)
                quadTo(491f, 864f, 475f, 848f)
                lineTo(278f, 650f)
                lineTo(330f, 596f)
                lineTo(450f, 630f)
                lineTo(450f, 280f)
                lineTo(510f, 280f)
                lineTo(510f, 710f)
                lineTo(387f, 675f)
                lineTo(518f, 805f)
                quadTo(525f, 813f, 533.5f, 816.5f)
                quadTo(542f, 820f, 553f, 820f)
                lineTo(740f, 820f)
                quadTo(778f, 820f, 804f, 793.56f)
                quadTo(830f, 767.12f, 830f, 730f)
                lineTo(830f, 530f)
                lineTo(890f, 530f)
                lineTo(890f, 730f)
                quadTo(890f, 793f, 846.5f, 836.5f)
                quadTo(803f, 880f, 740f, 880f)
                lineTo(553f, 880f)
                close()
                moveTo(577f, 590f)
                lineTo(577f, 400f)
                lineTo(637f, 400f)
                lineTo(637f, 590f)
                lineTo(577f, 590f)
                close()
                moveTo(703f, 590f)
                lineTo(703f, 450f)
                lineTo(763f, 450f)
                lineTo(763f, 590f)
                lineTo(703f, 590f)
                close()
                moveTo(740f, 820f)
                lineTo(518f, 820f)
                lineTo(740f, 820f)
                close()
                moveTo(80f, 760f)
                lineTo(80f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 360f)
                lineTo(780f, 360f)
                lineTo(780f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 700f)
                lineTo(243f, 700f)
                lineTo(302f, 760f)
                lineTo(80f, 760f)
                close()
            }
        }.build()
        return _TrackpadInput!!
    }

@Suppress("ObjectPropertyName")
private var _TrackpadInput: ImageVector? = null
