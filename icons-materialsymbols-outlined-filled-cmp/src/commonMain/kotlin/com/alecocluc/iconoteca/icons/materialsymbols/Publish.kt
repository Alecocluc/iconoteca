package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Publish: ImageVector
    get() {
        if (_Publish != null) {
            return _Publish!!
        }
        _Publish = ImageVector.Builder(
            name = "Publish",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 800f)
                lineTo(450f, 429f)
                lineTo(330f, 549f)
                lineTo(287f, 506f)
                lineTo(480f, 313f)
                lineTo(673f, 506f)
                lineTo(630f, 549f)
                lineTo(510f, 429f)
                lineTo(510f, 800f)
                lineTo(450f, 800f)
                close()
                moveTo(160f, 363f)
                lineTo(160f, 220f)
                quadTo(160f, 196f, 178f, 178f)
                quadTo(196f, 160f, 220f, 160f)
                lineTo(740f, 160f)
                quadTo(764f, 160f, 782f, 178f)
                quadTo(800f, 196f, 800f, 220f)
                lineTo(800f, 363f)
                lineTo(740f, 363f)
                lineTo(740f, 220f)
                lineTo(220f, 220f)
                lineTo(220f, 363f)
                lineTo(160f, 363f)
                close()
            }
        }.build()
        return _Publish!!
    }

@Suppress("ObjectPropertyName")
private var _Publish: ImageVector? = null
