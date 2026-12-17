package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ArrowTopLeft: ImageVector
    get() {
        if (_ArrowTopLeft != null) {
            return _ArrowTopLeft!!
        }
        _ArrowTopLeft = ImageVector.Builder(
            name = "ArrowTopLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(700f, 800f)
                lineTo(700f, 385f)
                lineTo(274f, 385f)
                lineTo(436f, 547f)
                lineTo(393f, 590f)
                lineTo(160f, 357f)
                lineTo(394f, 120f)
                lineTo(437f, 163f)
                lineTo(275f, 325f)
                lineTo(760f, 325f)
                lineTo(760f, 800f)
                lineTo(700f, 800f)
                close()
            }
        }.build()
        return _ArrowTopLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTopLeft: ImageVector? = null
