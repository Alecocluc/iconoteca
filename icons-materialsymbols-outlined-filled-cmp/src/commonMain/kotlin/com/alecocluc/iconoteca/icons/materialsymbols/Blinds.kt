package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Blinds: ImageVector
    get() {
        if (_Blinds != null) {
            return _Blinds!!
        }
        _Blinds = ImageVector.Builder(
            name = "Blinds",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 840f)
                lineTo(80f, 780f)
                lineTo(160f, 780f)
                lineTo(160f, 120f)
                lineTo(800f, 120f)
                lineTo(800f, 780f)
                lineTo(880f, 780f)
                lineTo(880f, 840f)
                lineTo(80f, 840f)
                close()
                moveTo(220f, 285f)
                lineTo(575f, 285f)
                lineTo(575f, 180f)
                lineTo(220f, 180f)
                lineTo(220f, 285f)
                close()
                moveTo(220f, 450f)
                lineTo(575f, 450f)
                lineTo(575f, 345f)
                lineTo(220f, 345f)
                lineTo(220f, 450f)
                close()
                moveTo(220f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 510f)
                lineTo(635f, 510f)
                lineTo(635f, 598f)
                quadTo(649f, 606f, 657f, 619.5f)
                quadTo(665f, 633f, 665f, 650f)
                quadTo(665f, 674.86f, 647.4f, 692.43f)
                quadTo(629.8f, 710f, 604.9f, 710f)
                quadTo(580f, 710f, 562.5f, 692.43f)
                quadTo(545f, 674.86f, 545f, 650f)
                quadTo(545f, 633f, 553f, 619.5f)
                quadTo(561f, 606f, 575f, 598f)
                lineTo(575f, 510f)
                lineTo(220f, 510f)
                lineTo(220f, 780f)
                close()
                moveTo(635f, 285f)
                lineTo(740f, 285f)
                lineTo(740f, 180f)
                lineTo(635f, 180f)
                lineTo(635f, 285f)
                close()
                moveTo(635f, 450f)
                lineTo(740f, 450f)
                lineTo(740f, 345f)
                lineTo(635f, 345f)
                lineTo(635f, 450f)
                close()
            }
        }.build()
        return _Blinds!!
    }

@Suppress("ObjectPropertyName")
private var _Blinds: ImageVector? = null
