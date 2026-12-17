package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.WindowClosed: ImageVector
    get() {
        if (_WindowClosed != null) {
            return _WindowClosed!!
        }
        _WindowClosed = ImageVector.Builder(
            name = "WindowClosed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(250f, 750f)
                lineTo(710f, 750f)
                lineTo(710f, 510f)
                lineTo(250f, 510f)
                lineTo(250f, 750f)
                close()
                moveTo(220f, 840f)
                quadTo(195.25f, 840f, 177.63f, 822.37f)
                quadTo(160f, 804.75f, 160f, 780f)
                lineTo(160f, 180f)
                quadTo(160f, 155.25f, 177.63f, 137.62f)
                quadTo(195.25f, 120f, 220f, 120f)
                lineTo(740f, 120f)
                quadTo(764.75f, 120f, 782.38f, 137.62f)
                quadTo(800f, 155.25f, 800f, 180f)
                lineTo(800f, 780f)
                quadTo(800f, 804.75f, 782.38f, 822.37f)
                quadTo(764.75f, 840f, 740f, 840f)
                lineTo(220f, 840f)
                close()
                moveTo(250f, 450f)
                lineTo(440f, 450f)
                lineTo(440f, 425f)
                quadTo(440f, 419f, 444.5f, 414.5f)
                quadTo(449f, 410f, 455f, 410f)
                lineTo(505f, 410f)
                quadTo(511f, 410f, 515.5f, 414.5f)
                quadTo(520f, 419f, 520f, 425f)
                lineTo(520f, 450f)
                lineTo(710f, 450f)
                lineTo(710f, 210f)
                lineTo(250f, 210f)
                lineTo(250f, 450f)
                close()
                moveTo(220f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 180f)
                lineTo(220f, 180f)
                lineTo(220f, 780f)
                close()
            }
        }.build()
        return _WindowClosed!!
    }

@Suppress("ObjectPropertyName")
private var _WindowClosed: ImageVector? = null
