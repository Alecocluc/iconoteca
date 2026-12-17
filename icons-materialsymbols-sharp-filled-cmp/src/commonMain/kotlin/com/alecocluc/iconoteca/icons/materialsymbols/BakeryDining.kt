package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.BakeryDining: ImageVector
    get() {
        if (_BakeryDining != null) {
            return _BakeryDining!!
        }
        _BakeryDining = ImageVector.Builder(
            name = "BakeryDining",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(831f, 723f)
                lineTo(720f, 683f)
                lineTo(803f, 478f)
                lineTo(888f, 653f)
                lineTo(831f, 723f)
                close()
                moveTo(585f, 705f)
                lineTo(655f, 272f)
                lineTo(809f, 333f)
                lineTo(657f, 705f)
                lineTo(585f, 705f)
                close()
                moveTo(317f, 705f)
                lineTo(165f, 333f)
                lineTo(319f, 272f)
                lineTo(389f, 705f)
                lineTo(317f, 705f)
                close()
                moveTo(143f, 723f)
                lineTo(86f, 653f)
                lineTo(171f, 478f)
                lineTo(254f, 683f)
                lineTo(143f, 723f)
                close()
                moveTo(439f, 705f)
                lineTo(363f, 210f)
                lineTo(611f, 210f)
                lineTo(535f, 705f)
                lineTo(439f, 705f)
                close()
            }
        }.build()
        return _BakeryDining!!
    }

@Suppress("ObjectPropertyName")
private var _BakeryDining: ImageVector? = null
