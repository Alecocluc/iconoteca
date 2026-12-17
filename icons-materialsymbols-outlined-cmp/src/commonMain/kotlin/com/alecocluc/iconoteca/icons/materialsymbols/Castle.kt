package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Castle: ImageVector
    get() {
        if (_Castle != null) {
            return _Castle!!
        }
        _Castle = ImageVector.Builder(
            name = "Castle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 840f)
                lineTo(40f, 370f)
                lineTo(100f, 370f)
                lineTo(100f, 450f)
                lineTo(210f, 450f)
                lineTo(210f, 120f)
                lineTo(270f, 120f)
                lineTo(270f, 200f)
                lineTo(370f, 200f)
                lineTo(370f, 120f)
                lineTo(430f, 120f)
                lineTo(430f, 200f)
                lineTo(530f, 200f)
                lineTo(530f, 120f)
                lineTo(590f, 120f)
                lineTo(590f, 200f)
                lineTo(690f, 200f)
                lineTo(690f, 120f)
                lineTo(750f, 120f)
                lineTo(750f, 450f)
                lineTo(860f, 450f)
                lineTo(860f, 370f)
                lineTo(920f, 370f)
                lineTo(920f, 840f)
                lineTo(570f, 840f)
                lineTo(570f, 720f)
                quadTo(570f, 682f, 544f, 656f)
                quadTo(518f, 630f, 480f, 630f)
                quadTo(442f, 630f, 416f, 656f)
                quadTo(390f, 682f, 390f, 720f)
                lineTo(390f, 840f)
                lineTo(40f, 840f)
                close()
                moveTo(100f, 780f)
                lineTo(330f, 780f)
                lineTo(330f, 720f)
                quadTo(330f, 657f, 373.5f, 613.5f)
                quadTo(417f, 570f, 480f, 570f)
                quadTo(543f, 570f, 586.5f, 613.5f)
                quadTo(630f, 657f, 630f, 720f)
                lineTo(630f, 780f)
                lineTo(860f, 780f)
                lineTo(860f, 510f)
                lineTo(690f, 510f)
                lineTo(690f, 260f)
                lineTo(270f, 260f)
                lineTo(270f, 510f)
                lineTo(100f, 510f)
                lineTo(100f, 780f)
                close()
                moveTo(370f, 470f)
                lineTo(430f, 470f)
                lineTo(430f, 360f)
                lineTo(370f, 360f)
                lineTo(370f, 470f)
                close()
                moveTo(530f, 470f)
                lineTo(590f, 470f)
                lineTo(590f, 360f)
                lineTo(530f, 360f)
                lineTo(530f, 470f)
                close()
                moveTo(480f, 520f)
                close()
            }
        }.build()
        return _Castle!!
    }

@Suppress("ObjectPropertyName")
private var _Castle: ImageVector? = null
