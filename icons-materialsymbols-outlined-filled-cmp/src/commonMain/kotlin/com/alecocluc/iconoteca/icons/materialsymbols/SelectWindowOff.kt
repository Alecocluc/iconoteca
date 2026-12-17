package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SelectWindowOff: ImageVector
    get() {
        if (_SelectWindowOff != null) {
            return _SelectWindowOff!!
        }
        _SelectWindowOff = ImageVector.Builder(
            name = "SelectWindowOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(833f, 919f)
                lineTo(407f, 493f)
                lineTo(140f, 493f)
                lineTo(140f, 820f)
                lineTo(646f, 820f)
                lineTo(646f, 646f)
                lineTo(706f, 706f)
                lineTo(706f, 820f)
                quadTo(706f, 844.75f, 688.38f, 862.37f)
                quadTo(670.75f, 880f, 646f, 880f)
                lineTo(140f, 880f)
                quadTo(115.25f, 880f, 97.63f, 862.37f)
                quadTo(80f, 844.75f, 80f, 820f)
                lineTo(80f, 433f)
                quadTo(80f, 408.25f, 97.63f, 390.62f)
                quadTo(115.25f, 373f, 140f, 373f)
                lineTo(255f, 373f)
                lineTo(255f, 341f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                close()
                moveTo(706f, 620f)
                lineTo(646f, 560f)
                lineTo(646f, 493f)
                lineTo(579f, 493f)
                lineTo(459f, 373f)
                lineTo(632f, 373f)
                quadTo(664f, 373f, 685f, 394f)
                quadTo(706f, 415f, 706f, 447f)
                lineTo(706f, 527f)
                lineTo(820f, 527f)
                lineTo(820f, 200f)
                lineTo(315f, 200f)
                lineTo(315f, 229f)
                lineTo(255f, 169f)
                lineTo(255f, 140f)
                quadTo(255f, 115f, 272.5f, 97.5f)
                quadTo(290f, 80f, 315f, 80f)
                lineTo(820f, 80f)
                quadTo(844.75f, 80f, 862.38f, 97.62f)
                quadTo(880f, 115.25f, 880f, 140f)
                lineTo(880f, 527f)
                quadTo(880f, 551.75f, 862.38f, 569.37f)
                quadTo(844.75f, 587f, 820f, 587f)
                lineTo(706f, 587f)
                lineTo(706f, 620f)
                close()
            }
        }.build()
        return _SelectWindowOff!!
    }

@Suppress("ObjectPropertyName")
private var _SelectWindowOff: ImageVector? = null
