package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Stop: ImageVector
    get() {
        if (_Stop != null) {
            return _Stop!!
        }
        _Stop = ImageVector.Builder(
            name = "Stop",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 660f)
                lineTo(240f, 300f)
                quadTo(240f, 275.25f, 257.63f, 257.62f)
                quadTo(275.25f, 240f, 300f, 240f)
                lineTo(660f, 240f)
                quadTo(684.75f, 240f, 702.38f, 257.62f)
                quadTo(720f, 275.25f, 720f, 300f)
                lineTo(720f, 660f)
                quadTo(720f, 684.75f, 702.38f, 702.37f)
                quadTo(684.75f, 720f, 660f, 720f)
                lineTo(300f, 720f)
                quadTo(275.25f, 720f, 257.63f, 702.37f)
                quadTo(240f, 684.75f, 240f, 660f)
                close()
                moveTo(300f, 660f)
                lineTo(660f, 660f)
                lineTo(660f, 300f)
                lineTo(300f, 300f)
                lineTo(300f, 660f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Stop!!
    }

@Suppress("ObjectPropertyName")
private var _Stop: ImageVector? = null
