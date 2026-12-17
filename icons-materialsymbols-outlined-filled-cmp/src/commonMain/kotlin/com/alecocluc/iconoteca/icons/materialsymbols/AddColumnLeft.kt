package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AddColumnLeft: ImageVector
    get() {
        if (_AddColumnLeft != null) {
            return _AddColumnLeft!!
        }
        _AddColumnLeft = ImageVector.Builder(
            name = "AddColumnLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(551f, 840f)
                lineTo(551f, 120f)
                lineTo(880f, 120f)
                lineTo(880f, 840f)
                lineTo(551f, 840f)
                close()
                moveTo(160f, 840f)
                lineTo(160f, 688f)
                quadTo(167.5f, 689f, 174.63f, 689.5f)
                quadTo(181.75f, 690f, 190f, 690f)
                quadTo(278f, 690f, 339f, 629.1f)
                quadTo(400f, 568.2f, 400f, 480f)
                quadTo(400f, 391.8f, 338.5f, 330.9f)
                quadTo(277f, 270f, 190f, 270f)
                quadTo(181.75f, 270f, 174.63f, 270.5f)
                quadTo(167.5f, 271f, 160f, 272f)
                lineTo(160f, 120f)
                lineTo(491f, 120f)
                lineTo(491f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(160f, 590f)
                lineTo(160f, 510f)
                lineTo(80f, 510f)
                lineTo(80f, 450f)
                lineTo(160f, 450f)
                lineTo(160f, 370f)
                lineTo(220f, 370f)
                lineTo(220f, 450f)
                lineTo(300f, 450f)
                lineTo(300f, 510f)
                lineTo(220f, 510f)
                lineTo(220f, 590f)
                lineTo(160f, 590f)
                close()
            }
        }.build()
        return _AddColumnLeft!!
    }

@Suppress("ObjectPropertyName")
private var _AddColumnLeft: ImageVector? = null
