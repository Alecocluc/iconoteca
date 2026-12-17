package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Upload: ImageVector
    get() {
        if (_Upload != null) {
            return _Upload!!
        }
        _Upload = ImageVector.Builder(
            name = "Upload",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 647f)
                lineTo(450f, 276f)
                lineTo(330f, 396f)
                lineTo(287f, 353f)
                lineTo(480f, 160f)
                lineTo(673f, 353f)
                lineTo(630f, 396f)
                lineTo(510f, 276f)
                lineTo(510f, 647f)
                lineTo(450f, 647f)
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
        return _Upload!!
    }

@Suppress("ObjectPropertyName")
private var _Upload: ImageVector? = null
