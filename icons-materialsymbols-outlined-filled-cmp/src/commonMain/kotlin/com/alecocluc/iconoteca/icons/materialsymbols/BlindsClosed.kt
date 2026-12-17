package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BlindsClosed: ImageVector
    get() {
        if (_BlindsClosed != null) {
            return _BlindsClosed!!
        }
        _BlindsClosed = ImageVector.Builder(
            name = "BlindsClosed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(604.9f, 900f)
                quadTo(580f, 900f, 562.5f, 882.43f)
                quadTo(545f, 864.86f, 545f, 840f)
                lineTo(80f, 840f)
                lineTo(80f, 780f)
                lineTo(160f, 780f)
                lineTo(160f, 120f)
                lineTo(800f, 120f)
                lineTo(800f, 780f)
                lineTo(880f, 780f)
                lineTo(880f, 840f)
                lineTo(665f, 840f)
                quadTo(665f, 864.86f, 647.4f, 882.43f)
                quadTo(629.8f, 900f, 604.9f, 900f)
                close()
                moveTo(220f, 285f)
                lineTo(575f, 285f)
                lineTo(575f, 180f)
                lineTo(220f, 180f)
                lineTo(220f, 285f)
                close()
                moveTo(635f, 285f)
                lineTo(740f, 285f)
                lineTo(740f, 180f)
                lineTo(635f, 180f)
                lineTo(635f, 285f)
                close()
                moveTo(220f, 450f)
                lineTo(575f, 450f)
                lineTo(575f, 345f)
                lineTo(220f, 345f)
                lineTo(220f, 450f)
                close()
                moveTo(635f, 450f)
                lineTo(740f, 450f)
                lineTo(740f, 345f)
                lineTo(635f, 345f)
                lineTo(635f, 450f)
                close()
                moveTo(220f, 615f)
                lineTo(575f, 615f)
                lineTo(575f, 510f)
                lineTo(220f, 510f)
                lineTo(220f, 615f)
                close()
                moveTo(635f, 615f)
                lineTo(740f, 615f)
                lineTo(740f, 510f)
                lineTo(635f, 510f)
                lineTo(635f, 615f)
                close()
                moveTo(220f, 780f)
                lineTo(575f, 780f)
                lineTo(575f, 675f)
                lineTo(220f, 675f)
                lineTo(220f, 780f)
                close()
                moveTo(635f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 675f)
                lineTo(635f, 675f)
                lineTo(635f, 780f)
                close()
            }
        }.build()
        return _BlindsClosed!!
    }

@Suppress("ObjectPropertyName")
private var _BlindsClosed: ImageVector? = null
