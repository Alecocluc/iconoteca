package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.StatMinus3: ImageVector
    get() {
        if (_StatMinus3 != null) {
            return _StatMinus3!!
        }
        _StatMinus3 = ImageVector.Builder(
            name = "StatMinus3",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 877f)
                lineTo(240f, 637f)
                lineTo(282f, 595f)
                lineTo(480f, 793f)
                lineTo(678f, 595f)
                lineTo(720f, 637f)
                lineTo(480f, 877f)
                close()
                moveTo(480f, 631f)
                lineTo(240f, 391f)
                lineTo(282f, 349f)
                lineTo(480f, 547f)
                lineTo(678f, 349f)
                lineTo(720f, 391f)
                lineTo(480f, 631f)
                close()
                moveTo(480f, 385f)
                lineTo(240f, 145f)
                lineTo(282f, 103f)
                lineTo(480f, 301f)
                lineTo(678f, 103f)
                lineTo(720f, 145f)
                lineTo(480f, 385f)
                close()
            }
        }.build()
        return _StatMinus3!!
    }

@Suppress("ObjectPropertyName")
private var _StatMinus3: ImageVector? = null
