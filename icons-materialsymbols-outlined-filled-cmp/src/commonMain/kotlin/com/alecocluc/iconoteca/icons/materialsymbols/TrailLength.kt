package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TrailLength: ImageVector
    get() {
        if (_TrailLength != null) {
            return _TrailLength!!
        }
        _TrailLength = ImageVector.Builder(
            name = "TrailLength",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(270f, 680f)
                lineTo(270f, 620f)
                lineTo(537f, 620f)
                quadTo(516f, 599f, 501f, 569f)
                quadTo(486f, 539f, 482f, 510f)
                lineTo(350f, 510f)
                lineTo(350f, 450f)
                lineTo(482f, 450f)
                quadTo(486f, 422f, 500.5f, 392.5f)
                quadTo(515f, 363f, 537f, 340f)
                lineTo(120f, 340f)
                lineTo(120f, 280f)
                lineTo(680f, 280f)
                quadTo(763f, 280f, 821.5f, 338.5f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 563f, 821.5f, 621.5f)
                quadTo(763f, 680f, 680f, 680f)
                lineTo(270f, 680f)
                close()
                moveTo(80f, 510f)
                lineTo(80f, 450f)
                lineTo(320f, 450f)
                lineTo(320f, 510f)
                lineTo(80f, 510f)
                close()
                moveTo(120f, 680f)
                lineTo(120f, 620f)
                lineTo(240f, 620f)
                lineTo(240f, 680f)
                lineTo(120f, 680f)
                close()
            }
        }.build()
        return _TrailLength!!
    }

@Suppress("ObjectPropertyName")
private var _TrailLength: ImageVector? = null
