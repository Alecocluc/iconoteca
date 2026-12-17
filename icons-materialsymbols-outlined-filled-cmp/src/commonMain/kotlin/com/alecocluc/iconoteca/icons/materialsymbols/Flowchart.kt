package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Flowchart: ImageVector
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
            }
        }.build()
        return _Flowchart!!
    }

@Suppress("ObjectPropertyName")
private var _Flowchart: ImageVector? = null
