package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AttachEmail: ImageVector
    get() {
        if (_AttachEmail != null) {
            return _AttachEmail!!
        }
        _AttachEmail = ImageVector.Builder(
            name = "AttachEmail",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(792f, 880f)
                quadTo(736f, 880f, 698f, 840f)
                quadTo(660f, 800f, 660f, 744f)
                lineTo(660f, 520f)
                quadTo(660f, 487f, 683.5f, 463.5f)
                quadTo(707f, 440f, 741f, 440f)
                quadTo(774f, 440f, 797f, 463.5f)
                quadTo(820f, 487f, 820f, 520f)
                lineTo(820f, 750f)
                lineTo(760f, 750f)
                lineTo(760f, 517f)
                quadTo(760f, 506f, 755.5f, 497.5f)
                quadTo(751f, 489f, 741f, 489f)
                quadTo(731f, 489f, 725.5f, 497.5f)
                quadTo(720f, 506f, 720f, 517f)
                lineTo(720f, 746f)
                quadTo(720f, 779f, 740f, 804f)
                quadTo(760f, 829f, 792f, 829f)
                quadTo(822f, 829f, 841f, 805.5f)
                quadTo(860f, 782f, 860f, 750f)
                lineTo(860f, 553f)
                lineTo(920f, 553f)
                lineTo(920f, 750f)
                quadTo(920f, 804f, 883f, 842f)
                quadTo(846f, 880f, 792f, 880f)
                close()
                moveTo(103f, 720f)
                quadTo(77f, 720f, 58.5f, 703f)
                quadTo(40f, 686f, 40f, 660f)
                lineTo(40f, 140f)
                quadTo(40f, 115f, 57.5f, 97.5f)
                quadTo(75f, 80f, 100f, 80f)
                lineTo(780f, 80f)
                quadTo(805f, 80f, 822.5f, 97.5f)
                quadTo(840f, 115f, 840f, 140f)
                lineTo(840f, 410f)
                lineTo(731f, 410f)
                quadTo(688f, 410f, 659f, 442.5f)
                quadTo(630f, 475f, 630f, 520f)
                lineTo(630f, 720f)
                lineTo(103f, 720f)
                close()
                moveTo(440f, 417f)
                lineTo(780f, 200f)
                lineTo(780f, 140f)
                lineTo(440f, 353f)
                lineTo(100f, 140f)
                lineTo(100f, 200f)
                lineTo(440f, 417f)
                close()
            }
        }.build()
        return _AttachEmail!!
    }

@Suppress("ObjectPropertyName")
private var _AttachEmail: ImageVector? = null
