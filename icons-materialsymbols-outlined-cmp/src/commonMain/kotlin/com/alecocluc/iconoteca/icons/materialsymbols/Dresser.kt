package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Dresser: ImageVector
    get() {
        if (_Dresser != null) {
            return _Dresser!!
        }
        _Dresser = ImageVector.Builder(
            name = "Dresser",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 840f)
                lineTo(160f, 180f)
                quadTo(160f, 155.25f, 177.63f, 137.62f)
                quadTo(195.25f, 120f, 220f, 120f)
                lineTo(740f, 120f)
                quadTo(764.75f, 120f, 782.38f, 137.62f)
                quadTo(800f, 155.25f, 800f, 180f)
                lineTo(800f, 840f)
                lineTo(740f, 840f)
                lineTo(740f, 760f)
                lineTo(220f, 760f)
                lineTo(220f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(220f, 440f)
                lineTo(450f, 440f)
                lineTo(450f, 180f)
                lineTo(220f, 180f)
                lineTo(220f, 440f)
                close()
                moveTo(510f, 280f)
                lineTo(740f, 280f)
                lineTo(740f, 180f)
                lineTo(510f, 180f)
                lineTo(510f, 280f)
                close()
                moveTo(510f, 440f)
                lineTo(740f, 440f)
                lineTo(740f, 340f)
                lineTo(510f, 340f)
                lineTo(510f, 440f)
                close()
                moveTo(410f, 630f)
                lineTo(550f, 630f)
                lineTo(550f, 570f)
                lineTo(410f, 570f)
                lineTo(410f, 630f)
                close()
                moveTo(220f, 500f)
                lineTo(220f, 700f)
                lineTo(740f, 700f)
                lineTo(740f, 500f)
                lineTo(220f, 500f)
                close()
                moveTo(220f, 500f)
                lineTo(220f, 700f)
                lineTo(220f, 500f)
                close()
            }
        }.build()
        return _Dresser!!
    }

@Suppress("ObjectPropertyName")
private var _Dresser: ImageVector? = null
