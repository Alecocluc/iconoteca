package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Pediatrics: ImageVector
    get() {
        if (_Pediatrics != null) {
            return _Pediatrics!!
        }
        _Pediatrics = ImageVector.Builder(
            name = "Pediatrics",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(290f, 260f)
                lineTo(290f, 200f)
                lineTo(450f, 200f)
                lineTo(450f, 80f)
                lineTo(510f, 80f)
                lineTo(510f, 200f)
                lineTo(670f, 200f)
                lineTo(670f, 260f)
                lineTo(290f, 260f)
                close()
                moveTo(280f, 880f)
                lineTo(280f, 430f)
                quadTo(280f, 380f, 315f, 345f)
                quadTo(350f, 310f, 400f, 310f)
                lineTo(560f, 310f)
                quadTo(610f, 310f, 645f, 345f)
                quadTo(680f, 380f, 680f, 430f)
                lineTo(680f, 880f)
                lineTo(280f, 880f)
                close()
                moveTo(340f, 820f)
                lineTo(620f, 820f)
                lineTo(620f, 430f)
                quadTo(620f, 404.5f, 602.75f, 387.25f)
                quadTo(585.5f, 370f, 560f, 370f)
                lineTo(400f, 370f)
                quadTo(374.5f, 370f, 357.25f, 387.25f)
                quadTo(340f, 404.5f, 340f, 430f)
                lineTo(340f, 480f)
                lineTo(470f, 480f)
                lineTo(470f, 540f)
                lineTo(340f, 540f)
                lineTo(340f, 650f)
                lineTo(470f, 650f)
                lineTo(470f, 710f)
                lineTo(340f, 710f)
                lineTo(340f, 820f)
                close()
                moveTo(340f, 820f)
                lineTo(340f, 370f)
                lineTo(340f, 820f)
                close()
            }
        }.build()
        return _Pediatrics!!
    }

@Suppress("ObjectPropertyName")
private var _Pediatrics: ImageVector? = null
