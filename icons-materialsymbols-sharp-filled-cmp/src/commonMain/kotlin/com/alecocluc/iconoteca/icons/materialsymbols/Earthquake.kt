package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Earthquake: ImageVector
    get() {
        if (_Earthquake != null) {
            return _Earthquake!!
        }
        _Earthquake = ImageVector.Builder(
            name = "Earthquake",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(337f, 880f)
                lineTo(228f, 510f)
                lineTo(80f, 510f)
                lineTo(80f, 450f)
                lineTo(273f, 450f)
                lineTo(355f, 727f)
                lineTo(496f, 80f)
                lineTo(544f, 80f)
                lineTo(643f, 526f)
                lineTo(717f, 280f)
                lineTo(761f, 280f)
                lineTo(822f, 450f)
                lineTo(880f, 450f)
                lineTo(880f, 510f)
                lineTo(779f, 510f)
                lineTo(742f, 407f)
                lineTo(662f, 680f)
                lineTo(616f, 680f)
                lineTo(520f, 255f)
                lineTo(384f, 880f)
                lineTo(337f, 880f)
                close()
            }
        }.build()
        return _Earthquake!!
    }

@Suppress("ObjectPropertyName")
private var _Earthquake: ImageVector? = null
