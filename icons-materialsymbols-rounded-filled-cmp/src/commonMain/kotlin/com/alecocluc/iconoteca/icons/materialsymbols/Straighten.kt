package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Straighten: ImageVector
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
                lineTo(270f, 240f)
                lineTo(270f, 450f)
                quadTo(270f, 463f, 278.5f, 471.5f)
                quadTo(287f, 480f, 300f, 480f)
                quadTo(313f, 480f, 321.5f, 471.5f)
                quadTo(330f, 463f, 330f, 450f)
                lineTo(330f, 240f)
                lineTo(450f, 240f)
                lineTo(450f, 450f)
                quadTo(450f, 463f, 458.5f, 471.5f)
                quadTo(467f, 480f, 480f, 480f)
                quadTo(493f, 480f, 501.5f, 471.5f)
                quadTo(510f, 463f, 510f, 450f)
                lineTo(510f, 240f)
                lineTo(630f, 240f)
                lineTo(630f, 450f)
                quadTo(630f, 463f, 638.5f, 471.5f)
                quadTo(647f, 480f, 660f, 480f)
                quadTo(673f, 480f, 681.5f, 471.5f)
                quadTo(690f, 463f, 690f, 450f)
                lineTo(690f, 240f)
                lineTo(820f, 240f)
                quadTo(844f, 240f, 862f, 258.5f)
                quadTo(880f, 277f, 880f, 300f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(140f, 720f)
                close()
            }
        }.build()
        return _Straighten!!
    }

@Suppress("ObjectPropertyName")
private var _Straighten: ImageVector? = null
