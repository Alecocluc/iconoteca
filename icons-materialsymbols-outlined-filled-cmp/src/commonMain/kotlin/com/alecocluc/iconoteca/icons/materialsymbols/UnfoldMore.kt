package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.UnfoldMore: ImageVector
    get() {
        if (_UnfoldMore != null) {
            return _UnfoldMore!!
        }
        _UnfoldMore = ImageVector.Builder(
            name = "UnfoldMore",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 840f)
                lineTo(300f, 660f)
                lineTo(344f, 616f)
                lineTo(480f, 752f)
                lineTo(616f, 616f)
                lineTo(660f, 660f)
                lineTo(480f, 840f)
                close()
                moveTo(344f, 348f)
                lineTo(300f, 304f)
                lineTo(480f, 124f)
                lineTo(660f, 304f)
                lineTo(616f, 348f)
                lineTo(480f, 212f)
                lineTo(344f, 348f)
                close()
            }
        }.build()
        return _UnfoldMore!!
    }

@Suppress("ObjectPropertyName")
private var _UnfoldMore: ImageVector? = null
