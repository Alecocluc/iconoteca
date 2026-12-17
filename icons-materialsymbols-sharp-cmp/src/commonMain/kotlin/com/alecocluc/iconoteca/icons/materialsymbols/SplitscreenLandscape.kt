package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SplitscreenLandscape: ImageVector
    get() {
        if (_SplitscreenLandscape != null) {
            return _SplitscreenLandscape!!
        }
        _SplitscreenLandscape = ImageVector.Builder(
            name = "SplitscreenLandscape",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(510f, 680f)
                lineTo(760f, 680f)
                lineTo(760f, 280f)
                lineTo(510f, 280f)
                lineTo(510f, 680f)
                close()
                moveTo(200f, 680f)
                lineTo(450f, 680f)
                lineTo(450f, 280f)
                lineTo(200f, 280f)
                lineTo(200f, 680f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(820f, 740f)
                close()
                moveTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(140f, 220f)
                close()
            }
        }.build()
        return _SplitscreenLandscape!!
    }

@Suppress("ObjectPropertyName")
private var _SplitscreenLandscape: ImageVector? = null
