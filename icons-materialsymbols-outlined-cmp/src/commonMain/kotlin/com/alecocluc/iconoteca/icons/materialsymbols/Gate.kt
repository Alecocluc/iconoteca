package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Gate: ImageVector
    get() {
        if (_Gate != null) {
            return _Gate!!
        }
        _Gate = ImageVector.Builder(
            name = "Gate",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 680f)
                lineTo(80f, 280f)
                lineTo(140f, 280f)
                lineTo(140f, 680f)
                lineTo(80f, 680f)
                close()
                moveTo(200f, 760f)
                lineTo(200f, 350f)
                quadTo(200f, 287f, 244f, 243.5f)
                quadTo(288f, 200f, 350f, 200f)
                lineTo(610f, 200f)
                quadTo(673f, 200f, 716.5f, 243.5f)
                quadTo(760f, 287f, 760f, 350f)
                lineTo(760f, 760f)
                lineTo(200f, 760f)
                close()
                moveTo(820f, 680f)
                lineTo(820f, 280f)
                lineTo(880f, 280f)
                lineTo(880f, 680f)
                lineTo(820f, 680f)
                close()
                moveTo(480f, 480f)
                close()
                moveTo(260f, 700f)
                lineTo(450f, 700f)
                lineTo(450f, 510f)
                lineTo(370f, 510f)
                lineTo(370f, 450f)
                lineTo(450f, 450f)
                lineTo(450f, 260f)
                lineTo(350f, 260f)
                quadTo(313f, 260f, 286.5f, 286f)
                quadTo(260f, 312f, 260f, 350f)
                lineTo(260f, 700f)
                close()
                moveTo(510f, 700f)
                lineTo(700f, 700f)
                lineTo(700f, 350f)
                quadTo(700f, 312f, 674f, 286f)
                quadTo(648f, 260f, 610f, 260f)
                lineTo(510f, 260f)
                lineTo(510f, 450f)
                lineTo(590f, 450f)
                lineTo(590f, 510f)
                lineTo(510f, 510f)
                lineTo(510f, 700f)
                close()
            }
        }.build()
        return _Gate!!
    }

@Suppress("ObjectPropertyName")
private var _Gate: ImageVector? = null
