package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Download: ImageVector
    get() {
        if (_Download != null) {
            return _Download!!
        }
        _Download = ImageVector.Builder(
            name = "Download",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 647f)
                lineTo(287f, 454f)
                lineTo(330f, 411f)
                lineTo(450f, 531f)
                lineTo(450f, 160f)
                lineTo(510f, 160f)
                lineTo(510f, 531f)
                lineTo(630f, 411f)
                lineTo(673f, 454f)
                lineTo(480f, 647f)
                close()
                moveTo(220f, 800f)
                quadTo(196f, 800f, 178f, 782f)
                quadTo(160f, 764f, 160f, 740f)
                lineTo(160f, 597f)
                lineTo(220f, 597f)
                lineTo(220f, 740f)
                lineTo(740f, 740f)
                lineTo(740f, 597f)
                lineTo(800f, 597f)
                lineTo(800f, 740f)
                quadTo(800f, 764f, 782f, 782f)
                quadTo(764f, 800f, 740f, 800f)
                lineTo(220f, 800f)
                close()
            }
        }.build()
        return _Download!!
    }

@Suppress("ObjectPropertyName")
private var _Download: ImageVector? = null
