package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CollapseAll: ImageVector
    get() {
        if (_CollapseAll != null) {
            return _CollapseAll!!
        }
        _CollapseAll = ImageVector.Builder(
            name = "CollapseAll",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(290f, 875f)
                lineTo(248f, 833f)
                lineTo(480f, 601f)
                lineTo(712f, 833f)
                lineTo(670f, 875f)
                lineTo(480f, 685f)
                lineTo(290f, 875f)
                close()
                moveTo(480f, 358f)
                lineTo(248f, 126f)
                lineTo(290f, 84f)
                lineTo(480f, 274f)
                lineTo(670f, 84f)
                lineTo(712f, 126f)
                lineTo(480f, 358f)
                close()
            }
        }.build()
        return _CollapseAll!!
    }

@Suppress("ObjectPropertyName")
private var _CollapseAll: ImageVector? = null
