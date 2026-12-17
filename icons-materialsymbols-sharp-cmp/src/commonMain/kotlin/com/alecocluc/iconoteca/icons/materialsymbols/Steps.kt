package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Steps: ImageVector
    get() {
        if (_Steps != null) {
            return _Steps!!
        }
        _Steps = ImageVector.Builder(
            name = "Steps",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(742f, 820f)
                lineTo(804f, 820f)
                lineTo(820f, 728f)
                lineTo(623f, 531f)
                lineTo(547f, 304f)
                lineTo(410f, 336f)
                lineTo(380f, 307f)
                lineTo(380f, 172f)
                lineTo(326f, 145f)
                lineTo(144f, 390f)
                lineTo(293f, 390f)
                lineTo(742f, 820f)
                close()
                moveTo(528f, 820f)
                lineTo(655f, 820f)
                lineTo(268f, 450f)
                lineTo(120f, 450f)
                lineTo(528f, 820f)
                close()
                moveTo(505f, 880f)
                lineTo(27f, 446f)
                lineTo(308f, 69f)
                lineTo(440f, 135f)
                lineTo(440f, 269f)
                lineTo(587f, 231f)
                lineTo(675f, 498f)
                lineTo(880f, 703f)
                lineTo(850f, 880f)
                lineTo(505f, 880f)
                close()
            }
        }.build()
        return _Steps!!
    }

@Suppress("ObjectPropertyName")
private var _Steps: ImageVector? = null
