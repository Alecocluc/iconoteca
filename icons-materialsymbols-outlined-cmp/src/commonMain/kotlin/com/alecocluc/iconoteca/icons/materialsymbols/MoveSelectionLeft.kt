package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MoveSelectionLeft: ImageVector
    get() {
        if (_MoveSelectionLeft != null) {
            return _MoveSelectionLeft!!
        }
        _MoveSelectionLeft = ImageVector.Builder(
            name = "MoveSelectionLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 720f)
                lineTo(80f, 240f)
                lineTo(560f, 240f)
                lineTo(560f, 720f)
                lineTo(80f, 720f)
                close()
                moveTo(140f, 660f)
                lineTo(500f, 660f)
                lineTo(500f, 300f)
                lineTo(140f, 300f)
                lineTo(140f, 660f)
                close()
                moveTo(660f, 300f)
                lineTo(660f, 240f)
                lineTo(720f, 240f)
                lineTo(720f, 300f)
                lineTo(660f, 300f)
                close()
                moveTo(660f, 720f)
                lineTo(660f, 660f)
                lineTo(720f, 660f)
                lineTo(720f, 720f)
                lineTo(660f, 720f)
                close()
                moveTo(820f, 300f)
                lineTo(820f, 240f)
                lineTo(880f, 240f)
                lineTo(880f, 300f)
                lineTo(820f, 300f)
                close()
                moveTo(820f, 510f)
                lineTo(820f, 450f)
                lineTo(880f, 450f)
                lineTo(880f, 510f)
                lineTo(820f, 510f)
                close()
                moveTo(820f, 720f)
                lineTo(820f, 660f)
                lineTo(880f, 660f)
                lineTo(880f, 720f)
                lineTo(820f, 720f)
                close()
                moveTo(320f, 480f)
                close()
            }
        }.build()
        return _MoveSelectionLeft!!
    }

@Suppress("ObjectPropertyName")
private var _MoveSelectionLeft: ImageVector? = null
