package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MoveSelectionDown: ImageVector
    get() {
        if (_MoveSelectionDown != null) {
            return _MoveSelectionDown!!
        }
        _MoveSelectionDown = ImageVector.Builder(
            name = "MoveSelectionDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 880f)
                lineTo(240f, 400f)
                lineTo(720f, 400f)
                lineTo(720f, 880f)
                lineTo(240f, 880f)
                close()
                moveTo(300f, 820f)
                lineTo(660f, 820f)
                lineTo(660f, 460f)
                lineTo(300f, 460f)
                lineTo(300f, 820f)
                close()
                moveTo(240f, 300f)
                lineTo(240f, 240f)
                lineTo(300f, 240f)
                lineTo(300f, 300f)
                lineTo(240f, 300f)
                close()
                moveTo(660f, 300f)
                lineTo(660f, 240f)
                lineTo(720f, 240f)
                lineTo(720f, 300f)
                lineTo(660f, 300f)
                close()
                moveTo(240f, 140f)
                lineTo(240f, 80f)
                lineTo(300f, 80f)
                lineTo(300f, 140f)
                lineTo(240f, 140f)
                close()
                moveTo(450f, 140f)
                lineTo(450f, 80f)
                lineTo(510f, 80f)
                lineTo(510f, 140f)
                lineTo(450f, 140f)
                close()
                moveTo(660f, 140f)
                lineTo(660f, 80f)
                lineTo(720f, 80f)
                lineTo(720f, 140f)
                lineTo(660f, 140f)
                close()
                moveTo(480f, 640f)
                close()
            }
        }.build()
        return _MoveSelectionDown!!
    }

@Suppress("ObjectPropertyName")
private var _MoveSelectionDown: ImageVector? = null
