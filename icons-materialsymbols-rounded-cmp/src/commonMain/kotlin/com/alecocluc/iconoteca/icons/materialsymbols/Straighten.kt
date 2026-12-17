package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Straighten: ImageVector
    get() {
        if (_Straighten != null) {
            return _Straighten!!
        }
        _Straighten = ImageVector.Builder(
            name = "Straighten",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 720f)
                quadTo(116f, 720f, 98f, 702f)
                quadTo(80f, 684f, 80f, 660f)
                lineTo(80f, 300f)
                quadTo(80f, 277f, 98f, 258.5f)
                quadTo(116f, 240f, 140f, 240f)
                lineTo(820f, 240f)
                quadTo(844f, 240f, 862f, 258.5f)
                quadTo(880f, 277f, 880f, 300f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(140f, 720f)
                close()
                moveTo(140f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 300f)
                lineTo(690f, 300f)
                lineTo(690f, 450f)
                quadTo(690f, 462.75f, 681.32f, 471.37f)
                quadTo(672.65f, 480f, 659.82f, 480f)
                quadTo(647f, 480f, 638.5f, 471.37f)
                quadTo(630f, 462.75f, 630f, 450f)
                lineTo(630f, 300f)
                lineTo(510f, 300f)
                lineTo(510f, 450f)
                quadTo(510f, 462.75f, 501.32f, 471.37f)
                quadTo(492.65f, 480f, 479.82f, 480f)
                quadTo(467f, 480f, 458.5f, 471.37f)
                quadTo(450f, 462.75f, 450f, 450f)
                lineTo(450f, 300f)
                lineTo(330f, 300f)
                lineTo(330f, 450f)
                quadTo(330f, 462.75f, 321.32f, 471.37f)
                quadTo(312.65f, 480f, 299.82f, 480f)
                quadTo(287f, 480f, 278.5f, 471.37f)
                quadTo(270f, 462.75f, 270f, 450f)
                lineTo(270f, 300f)
                lineTo(140f, 300f)
                lineTo(140f, 660f)
                close()
                moveTo(300f, 480f)
                close()
                moveTo(480f, 480f)
                close()
                moveTo(660f, 480f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Straighten!!
    }

@Suppress("ObjectPropertyName")
private var _Straighten: ImageVector? = null
