package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PlaylistRemove: ImageVector
    get() {
        if (_PlaylistRemove != null) {
            return _PlaylistRemove!!
        }
        _PlaylistRemove = ImageVector.Builder(
            name = "PlaylistRemove",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(571f, 880f)
                lineTo(528f, 837f)
                lineTo(642f, 724f)
                lineTo(528f, 611f)
                lineTo(571f, 568f)
                lineTo(684f, 682f)
                lineTo(797f, 568f)
                lineTo(840f, 611f)
                lineTo(726f, 724f)
                lineTo(840f, 837f)
                lineTo(797f, 880f)
                lineTo(684f, 766f)
                lineTo(571f, 880f)
                close()
                moveTo(120f, 630f)
                lineTo(120f, 570f)
                lineTo(420f, 570f)
                lineTo(420f, 630f)
                lineTo(120f, 630f)
                close()
                moveTo(120f, 465f)
                lineTo(120f, 405f)
                lineTo(590f, 405f)
                lineTo(590f, 465f)
                lineTo(120f, 465f)
                close()
                moveTo(120f, 300f)
                lineTo(120f, 240f)
                lineTo(590f, 240f)
                lineTo(590f, 300f)
                lineTo(120f, 300f)
                close()
            }
        }.build()
        return _PlaylistRemove!!
    }

@Suppress("ObjectPropertyName")
private var _PlaylistRemove: ImageVector? = null
