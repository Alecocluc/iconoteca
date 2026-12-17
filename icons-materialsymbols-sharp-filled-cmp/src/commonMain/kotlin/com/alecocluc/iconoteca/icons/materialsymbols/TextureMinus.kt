package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.TextureMinus: ImageVector
    get() {
        if (_TextureMinus != null) {
            return _TextureMinus!!
        }
        _TextureMinus = ImageVector.Builder(
            name = "TextureMinus",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(161f, 840f)
                lineTo(120f, 840f)
                lineTo(120f, 795f)
                lineTo(798f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 164f)
                lineTo(161f, 840f)
                close()
                moveTo(398f, 840f)
                lineTo(520f, 718f)
                lineTo(520f, 840f)
                lineTo(398f, 840f)
                close()
                moveTo(580f, 780f)
                lineTo(580f, 720f)
                lineTo(880f, 720f)
                lineTo(880f, 780f)
                lineTo(580f, 780f)
                close()
                moveTo(120f, 562f)
                lineTo(120f, 476f)
                lineTo(476f, 120f)
                lineTo(562f, 120f)
                lineTo(120f, 562f)
                close()
                moveTo(578f, 660f)
                lineTo(840f, 398f)
                lineTo(840f, 484f)
                lineTo(664f, 660f)
                lineTo(578f, 660f)
                close()
                moveTo(120f, 242f)
                lineTo(120f, 120f)
                lineTo(242f, 120f)
                lineTo(120f, 242f)
                close()
            }
        }.build()
        return _TextureMinus!!
    }

@Suppress("ObjectPropertyName")
private var _TextureMinus: ImageVector? = null
