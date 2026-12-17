package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CodeXml: ImageVector
    get() {
        if (_CodeXml != null) {
            return _CodeXml!!
        }
        _CodeXml = ImageVector.Builder(
            name = "CodeXml",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 666f)
                lineTo(54f, 480f)
                lineTo(240f, 294f)
                lineTo(282f, 336f)
                lineTo(139f, 480f)
                lineTo(282f, 624f)
                lineTo(240f, 666f)
                close()
                moveTo(412f, 799f)
                lineTo(354f, 781f)
                lineTo(549f, 161f)
                lineTo(606f, 178f)
                lineTo(412f, 799f)
                close()
                moveTo(720f, 666f)
                lineTo(678f, 624f)
                lineTo(821f, 480f)
                lineTo(678f, 336f)
                lineTo(720f, 294f)
                lineTo(906f, 480f)
                lineTo(720f, 666f)
                close()
            }
        }.build()
        return _CodeXml!!
    }

@Suppress("ObjectPropertyName")
private var _CodeXml: ImageVector? = null
