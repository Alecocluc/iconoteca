package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FitScreen: ImageVector
    get() {
        if (_FitScreen != null) {
            return _FitScreen!!
        }
        _FitScreen = ImageVector.Builder(
            name = "FitScreen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(820f, 350f)
                lineTo(820f, 220f)
                lineTo(690f, 220f)
                lineTo(690f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 350f)
                lineTo(820f, 350f)
                close()
                moveTo(80f, 350f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(270f, 160f)
                lineTo(270f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 350f)
                lineTo(80f, 350f)
                close()
                moveTo(690f, 800f)
                lineTo(690f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 610f)
                lineTo(880f, 610f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(690f, 800f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 610f)
                lineTo(140f, 610f)
                lineTo(140f, 740f)
                lineTo(270f, 740f)
                lineTo(270f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(200f, 680f)
                lineTo(200f, 280f)
                lineTo(760f, 280f)
                lineTo(760f, 680f)
                lineTo(200f, 680f)
                close()
                moveTo(260f, 620f)
                lineTo(700f, 620f)
                lineTo(700f, 340f)
                lineTo(260f, 340f)
                lineTo(260f, 620f)
                close()
                moveTo(260f, 620f)
                lineTo(260f, 340f)
                lineTo(260f, 620f)
                close()
            }
        }.build()
        return _FitScreen!!
    }

@Suppress("ObjectPropertyName")
private var _FitScreen: ImageVector? = null
