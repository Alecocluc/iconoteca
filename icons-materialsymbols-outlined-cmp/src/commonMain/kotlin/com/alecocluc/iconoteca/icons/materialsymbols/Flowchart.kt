package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Flowchart: ImageVector
    get() {
        if (_Flowchart != null) {
            return _Flowchart!!
        }
        _Flowchart = ImageVector.Builder(
            name = "Flowchart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(614f, 800f)
                lineTo(614f, 717f)
                lineTo(450f, 717f)
                lineTo(450f, 510f)
                lineTo(345f, 510f)
                lineTo(345f, 593f)
                lineTo(80f, 593f)
                lineTo(80f, 367f)
                lineTo(345f, 367f)
                lineTo(345f, 450f)
                lineTo(450f, 450f)
                lineTo(450f, 243f)
                lineTo(614f, 243f)
                lineTo(614f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 386f)
                lineTo(614f, 386f)
                lineTo(614f, 303f)
                lineTo(510f, 303f)
                lineTo(510f, 657f)
                lineTo(614f, 657f)
                lineTo(614f, 575f)
                lineTo(880f, 575f)
                lineTo(880f, 800f)
                lineTo(614f, 800f)
                close()
                moveTo(674f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 635f)
                lineTo(674f, 635f)
                lineTo(674f, 740f)
                close()
                moveTo(140f, 533f)
                lineTo(285f, 533f)
                lineTo(285f, 427f)
                lineTo(140f, 427f)
                lineTo(140f, 533f)
                close()
                moveTo(674f, 326f)
                lineTo(820f, 326f)
                lineTo(820f, 220f)
                lineTo(674f, 220f)
                lineTo(674f, 326f)
                close()
                moveTo(674f, 740f)
                lineTo(674f, 635f)
                lineTo(674f, 740f)
                close()
                moveTo(285f, 533f)
                lineTo(285f, 427f)
                lineTo(285f, 533f)
                close()
                moveTo(674f, 326f)
                lineTo(674f, 220f)
                lineTo(674f, 326f)
                close()
            }
        }.build()
        return _Flowchart!!
    }

@Suppress("ObjectPropertyName")
private var _Flowchart: ImageVector? = null
