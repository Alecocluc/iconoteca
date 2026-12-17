package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Quickreply: ImageVector
    get() {
        if (_Quickreply != null) {
            return _Quickreply!!
        }
        _Quickreply = ImageVector.Builder(
            name = "Quickreply",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 420f)
                lineTo(820f, 420f)
                lineTo(820f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 740f)
                lineTo(214f, 660f)
                lineTo(646f, 660f)
                lineTo(646f, 720f)
                lineTo(240f, 720f)
                lineTo(80f, 880f)
                close()
                moveTo(140f, 660f)
                lineTo(140f, 140f)
                lineTo(140f, 660f)
                close()
                moveTo(766f, 920f)
                lineTo(766f, 720f)
                lineTo(706f, 720f)
                lineTo(706f, 480f)
                lineTo(851f, 480f)
                lineTo(793f, 650f)
                lineTo(880f, 650f)
                lineTo(766f, 920f)
                close()
            }
        }.build()
        return _Quickreply!!
    }

@Suppress("ObjectPropertyName")
private var _Quickreply: ImageVector? = null
