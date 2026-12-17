package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Crop32: ImageVector
    get() {
        if (_Crop32 != null) {
            return _Crop32!!
        }
        _Crop32 = ImageVector.Builder(
            name = "Crop32",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 720f)
                quadTo(156f, 720f, 138f, 702f)
                quadTo(120f, 684f, 120f, 660f)
                lineTo(120f, 300f)
                quadTo(120f, 276f, 138f, 258f)
                quadTo(156f, 240f, 180f, 240f)
                lineTo(780f, 240f)
                quadTo(804f, 240f, 822f, 258f)
                quadTo(840f, 276f, 840f, 300f)
                lineTo(840f, 660f)
                quadTo(840f, 684f, 822f, 702f)
                quadTo(804f, 720f, 780f, 720f)
                lineTo(180f, 720f)
                close()
                moveTo(180f, 660f)
                lineTo(780f, 660f)
                lineTo(780f, 300f)
                lineTo(180f, 300f)
                lineTo(180f, 660f)
                close()
                moveTo(180f, 660f)
                lineTo(180f, 300f)
                lineTo(180f, 660f)
                close()
            }
        }.build()
        return _Crop32!!
    }

@Suppress("ObjectPropertyName")
private var _Crop32: ImageVector? = null
