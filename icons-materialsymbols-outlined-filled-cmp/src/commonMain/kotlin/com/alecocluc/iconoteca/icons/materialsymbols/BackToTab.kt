package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BackToTab: ImageVector
    get() {
        if (_BackToTab != null) {
            return _BackToTab!!
        }
        _BackToTab = ImageVector.Builder(
            name = "BackToTab",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(340f, 463f)
                lineTo(140f, 263f)
                lineTo(140f, 440f)
                lineTo(80f, 440f)
                lineTo(80f, 160f)
                lineTo(360f, 160f)
                lineTo(360f, 220f)
                lineTo(182f, 220f)
                lineTo(383f, 420f)
                lineTo(340f, 463f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 510f)
                lineTo(140f, 510f)
                lineTo(140f, 740f)
                lineTo(480f, 740f)
                lineTo(480f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(820f, 520f)
                lineTo(820f, 220f)
                lineTo(430f, 220f)
                lineTo(430f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 520f)
                lineTo(820f, 520f)
                close()
                moveTo(880f, 580f)
                lineTo(880f, 800f)
                lineTo(540f, 800f)
                lineTo(540f, 580f)
                lineTo(880f, 580f)
                close()
            }
        }.build()
        return _BackToTab!!
    }

@Suppress("ObjectPropertyName")
private var _BackToTab: ImageVector? = null
