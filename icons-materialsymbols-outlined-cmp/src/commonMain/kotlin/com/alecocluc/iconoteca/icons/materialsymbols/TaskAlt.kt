package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.TaskAlt: ImageVector
    get() {
        if (_TaskAlt != null) {
            return _TaskAlt!!
        }
        _TaskAlt = ImageVector.Builder(
            name = "TaskAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(395f, 880f, 322f, 849.5f)
                quadTo(249f, 819f, 195f, 765f)
                quadTo(141f, 711f, 110.5f, 638f)
                quadTo(80f, 565f, 80f, 480f)
                quadTo(80f, 396f, 110.5f, 323f)
                quadTo(141f, 250f, 195f, 196f)
                quadTo(249f, 142f, 322f, 111f)
                quadTo(395f, 80f, 480f, 80f)
                quadTo(555f, 80f, 620f, 104f)
                quadTo(685f, 128f, 737f, 170f)
                lineTo(694f, 213f)
                quadTo(650f, 178f, 596f, 159f)
                quadTo(542f, 140f, 480f, 140f)
                quadTo(335f, 140f, 237.5f, 237.5f)
                quadTo(140f, 335f, 140f, 480f)
                quadTo(140f, 625f, 237.5f, 722.5f)
                quadTo(335f, 820f, 480f, 820f)
                quadTo(625f, 820f, 722.5f, 722.5f)
                quadTo(820f, 625f, 820f, 480f)
                quadTo(820f, 450f, 815.5f, 421.5f)
                quadTo(811f, 393f, 802f, 366f)
                lineTo(848f, 320f)
                quadTo(864f, 357f, 872f, 397f)
                quadTo(880f, 437f, 880f, 480f)
                quadTo(880f, 565f, 849f, 638f)
                quadTo(818f, 711f, 764f, 765f)
                quadTo(710f, 819f, 637f, 849.5f)
                quadTo(564f, 880f, 480f, 880f)
                close()
                moveTo(421f, 662f)
                lineTo(256f, 496f)
                lineTo(301f, 451f)
                lineTo(421f, 571f)
                lineTo(835f, 157f)
                lineTo(881f, 202f)
                lineTo(421f, 662f)
                close()
            }
        }.build()
        return _TaskAlt!!
    }

@Suppress("ObjectPropertyName")
private var _TaskAlt: ImageVector? = null
