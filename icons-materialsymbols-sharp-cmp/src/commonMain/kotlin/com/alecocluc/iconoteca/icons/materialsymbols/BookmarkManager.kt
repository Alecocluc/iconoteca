package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.BookmarkManager: ImageVector
    get() {
        if (_BookmarkManager != null) {
            return _BookmarkManager!!
        }
        _BookmarkManager = ImageVector.Builder(
            name = "BookmarkManager",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(421f, 160f)
                lineTo(481f, 220f)
                lineTo(880f, 220f)
                lineTo(880f, 354f)
                lineTo(820f, 413f)
                lineTo(820f, 280f)
                lineTo(456f, 280f)
                lineTo(396f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(500f, 740f)
                lineTo(500f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(560f, 880f)
                lineTo(560f, 757f)
                lineTo(823f, 495f)
                lineTo(945f, 617f)
                lineTo(683f, 880f)
                lineTo(560f, 880f)
                close()
                moveTo(860f, 617f)
                lineTo(823f, 580f)
                lineTo(860f, 617f)
                close()
                moveTo(620f, 820f)
                lineTo(658f, 820f)
                lineTo(779f, 698f)
                lineTo(761f, 679f)
                lineTo(742f, 661f)
                lineTo(620f, 782f)
                lineTo(620f, 820f)
                close()
                moveTo(761f, 679f)
                lineTo(742f, 661f)
                lineTo(779f, 698f)
                lineTo(761f, 679f)
                close()
            }
        }.build()
        return _BookmarkManager!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkManager: ImageVector? = null
