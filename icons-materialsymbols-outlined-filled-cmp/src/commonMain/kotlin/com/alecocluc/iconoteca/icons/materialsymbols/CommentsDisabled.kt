package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CommentsDisabled: ImageVector
    get() {
        if (_CommentsDisabled != null) {
            return _CommentsDisabled!!
        }
        _CommentsDisabled = ImageVector.Builder(
            name = "CommentsDisabled",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(833f, 919f)
                lineTo(634f, 720f)
                lineTo(140f, 720f)
                quadTo(117f, 720f, 98.5f, 701.5f)
                quadTo(80f, 683f, 80f, 660f)
                lineTo(80f, 166f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                close()
                moveTo(880f, 794f)
                lineTo(646f, 560f)
                lineTo(720f, 560f)
                lineTo(720f, 500f)
                lineTo(586f, 500f)
                lineTo(516f, 430f)
                lineTo(720f, 430f)
                lineTo(720f, 370f)
                lineTo(456f, 370f)
                lineTo(386f, 300f)
                lineTo(720f, 300f)
                lineTo(720f, 240f)
                lineTo(326f, 240f)
                lineTo(166f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98.5f)
                quadTo(880f, 117f, 880f, 140f)
                lineTo(880f, 794f)
                close()
                moveTo(240f, 560f)
                lineTo(474f, 560f)
                lineTo(414f, 500f)
                lineTo(240f, 500f)
                lineTo(240f, 560f)
                close()
                moveTo(240f, 430f)
                lineTo(344f, 430f)
                lineTo(284f, 370f)
                lineTo(240f, 370f)
                lineTo(240f, 430f)
                close()
            }
        }.build()
        return _CommentsDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _CommentsDisabled: ImageVector? = null
