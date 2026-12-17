package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MoveSelectionRight: ImageVector
    get() {
        if (_MoveSelectionRight != null) {
            return _MoveSelectionRight!!
        }
        _MoveSelectionRight = ImageVector.Builder(
            name = "MoveSelectionRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(400f, 720f)
                lineTo(400f, 240f)
                lineTo(880f, 240f)
                lineTo(880f, 720f)
                lineTo(400f, 720f)
                close()
                moveTo(460f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 300f)
                lineTo(460f, 300f)
                lineTo(460f, 660f)
                close()
                moveTo(240f, 720f)
                lineTo(240f, 660f)
                lineTo(300f, 660f)
                lineTo(300f, 720f)
                lineTo(240f, 720f)
                close()
                moveTo(240f, 300f)
                lineTo(240f, 240f)
                lineTo(300f, 240f)
                lineTo(300f, 300f)
                lineTo(240f, 300f)
                close()
                moveTo(80f, 720f)
                lineTo(80f, 660f)
                lineTo(140f, 660f)
                lineTo(140f, 720f)
                lineTo(80f, 720f)
                close()
                moveTo(80f, 510f)
                lineTo(80f, 450f)
                lineTo(140f, 450f)
                lineTo(140f, 510f)
                lineTo(80f, 510f)
                close()
                moveTo(80f, 300f)
                lineTo(80f, 240f)
                lineTo(140f, 240f)
                lineTo(140f, 300f)
                lineTo(80f, 300f)
                close()
                moveTo(640f, 480f)
                close()
            }
        }.build()
        return _MoveSelectionRight!!
    }

@Suppress("ObjectPropertyName")
private var _MoveSelectionRight: ImageVector? = null
