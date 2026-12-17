package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Sdk: ImageVector
    get() {
        if (_Sdk != null) {
            return _Sdk!!
        }
        _Sdk = ImageVector.Builder(
            name = "Sdk",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 228f)
                lineTo(203f, 120f)
                lineTo(758f, 120f)
                lineTo(840f, 227f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(198f, 225f)
                lineTo(763f, 225f)
                lineTo(727f, 180f)
                lineTo(234f, 180f)
                lineTo(198f, 225f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 285f)
                lineTo(180f, 285f)
                lineTo(180f, 780f)
                close()
                moveTo(640f, 533f)
                lineTo(550f, 623f)
                lineTo(590f, 663f)
                lineTo(720f, 533f)
                lineTo(590f, 403f)
                lineTo(550f, 443f)
                lineTo(640f, 533f)
                close()
                moveTo(320f, 537f)
                lineTo(410f, 447f)
                lineTo(370f, 407f)
                lineTo(240f, 537f)
                lineTo(370f, 667f)
                lineTo(410f, 627f)
                lineTo(320f, 537f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 285f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _Sdk!!
    }

@Suppress("ObjectPropertyName")
private var _Sdk: ImageVector? = null
