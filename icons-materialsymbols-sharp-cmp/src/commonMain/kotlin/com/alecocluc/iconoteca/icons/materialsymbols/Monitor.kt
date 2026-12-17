package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Monitor: ImageVector
    get() {
        if (_Monitor != null) {
            return _Monitor!!
        }
        _Monitor = ImageVector.Builder(
            name = "Monitor",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 840f)
                lineTo(260f, 767f)
                lineTo(307f, 720f)
                lineTo(80f, 720f)
                lineTo(80f, 120f)
                lineTo(880f, 120f)
                lineTo(880f, 720f)
                lineTo(652f, 720f)
                lineTo(700f, 767f)
                lineTo(700f, 840f)
                lineTo(260f, 840f)
                close()
                moveTo(140f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 660f)
                close()
                moveTo(140f, 660f)
                lineTo(140f, 180f)
                lineTo(140f, 660f)
                close()
            }
        }.build()
        return _Monitor!!
    }

@Suppress("ObjectPropertyName")
private var _Monitor: ImageVector? = null
