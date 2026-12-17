package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Drafts: ImageVector
    get() {
        if (_Drafts != null) {
            return _Drafts!!
        }
        _Drafts = ImageVector.Builder(
            name = "Drafts",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 40f)
                lineTo(880f, 279f)
                lineTo(880f, 840f)
                lineTo(80f, 840f)
                lineTo(80f, 279f)
                lineTo(480f, 40f)
                close()
                moveTo(480f, 506f)
                lineTo(816f, 309f)
                lineTo(480f, 107f)
                lineTo(144f, 309f)
                lineTo(480f, 506f)
                close()
                moveTo(480f, 573f)
                lineTo(140f, 373f)
                lineTo(140f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 373f)
                lineTo(480f, 573f)
                close()
                moveTo(480f, 780f)
                lineTo(820f, 780f)
                lineTo(140f, 780f)
                lineTo(480f, 780f)
                close()
            }
        }.build()
        return _Drafts!!
    }

@Suppress("ObjectPropertyName")
private var _Drafts: ImageVector? = null
