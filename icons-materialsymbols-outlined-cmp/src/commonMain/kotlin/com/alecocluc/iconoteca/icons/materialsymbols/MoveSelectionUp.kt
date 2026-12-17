package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MoveSelectionUp: ImageVector
    get() {
        if (_MoveSelectionUp != null) {
            return _MoveSelectionUp!!
        }
        _MoveSelectionUp = ImageVector.Builder(
            name = "MoveSelectionUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 560f)
                lineTo(240f, 80f)
                lineTo(720f, 80f)
                lineTo(720f, 560f)
                lineTo(240f, 560f)
                close()
                moveTo(300f, 500f)
                lineTo(660f, 500f)
                lineTo(660f, 140f)
                lineTo(300f, 140f)
                lineTo(300f, 500f)
                close()
                moveTo(660f, 720f)
                lineTo(660f, 660f)
                lineTo(720f, 660f)
                lineTo(720f, 720f)
                lineTo(660f, 720f)
                close()
                moveTo(240f, 720f)
                lineTo(240f, 660f)
                lineTo(300f, 660f)
                lineTo(300f, 720f)
                lineTo(240f, 720f)
                close()
                moveTo(660f, 880f)
                lineTo(660f, 820f)
                lineTo(720f, 820f)
                lineTo(720f, 880f)
                lineTo(660f, 880f)
                close()
                moveTo(450f, 880f)
                lineTo(450f, 820f)
                lineTo(510f, 820f)
                lineTo(510f, 880f)
                lineTo(450f, 880f)
                close()
                moveTo(240f, 880f)
                lineTo(240f, 820f)
                lineTo(300f, 820f)
                lineTo(300f, 880f)
                lineTo(240f, 880f)
                close()
                moveTo(480f, 320f)
                close()
            }
        }.build()
        return _MoveSelectionUp!!
    }

@Suppress("ObjectPropertyName")
private var _MoveSelectionUp: ImageVector? = null
