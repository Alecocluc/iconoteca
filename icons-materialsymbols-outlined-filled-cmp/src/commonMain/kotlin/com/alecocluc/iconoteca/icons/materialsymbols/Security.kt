package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Security: ImageVector
    get() {
        if (_Security != null) {
            return _Security!!
        }
        _Security = ImageVector.Builder(
            name = "Security",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(340f, 845f, 250f, 717.5f)
                quadTo(160f, 590f, 160f, 438f)
                lineTo(160f, 200f)
                lineTo(480f, 80f)
                lineTo(800f, 200f)
                lineTo(800f, 438f)
                quadTo(800f, 590f, 710f, 717.5f)
                quadTo(620f, 845f, 480f, 880f)
                close()
                moveTo(480f, 818f)
                quadTo(586f, 783f, 655.5f, 689.5f)
                quadTo(725f, 596f, 737f, 480f)
                lineTo(480f, 480f)
                lineTo(480f, 145f)
                lineTo(220f, 242f)
                lineTo(220f, 438f)
                quadTo(220f, 450f, 220.5f, 458.5f)
                quadTo(221f, 467f, 223f, 480f)
                lineTo(480f, 480f)
                lineTo(480f, 818f)
                close()
            }
        }.build()
        return _Security!!
    }

@Suppress("ObjectPropertyName")
private var _Security: ImageVector? = null
