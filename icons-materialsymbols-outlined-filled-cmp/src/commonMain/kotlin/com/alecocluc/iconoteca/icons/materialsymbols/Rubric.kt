package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Rubric: ImageVector
    get() {
        if (_Rubric != null) {
            return _Rubric!!
        }
        _Rubric = ImageVector.Builder(
            name = "Rubric",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 840f)
                lineTo(160f, 120f)
                lineTo(800f, 120f)
                lineTo(800f, 510f)
                lineTo(220f, 510f)
                lineTo(220f, 615f)
                lineTo(450f, 615f)
                lineTo(450f, 675f)
                lineTo(220f, 675f)
                lineTo(220f, 780f)
                lineTo(450f, 780f)
                lineTo(450f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(634f, 840f)
                lineTo(520f, 726f)
                lineTo(563f, 683f)
                lineTo(634f, 754f)
                lineTo(786f, 602f)
                lineTo(829f, 645f)
                lineTo(634f, 840f)
                close()
                moveTo(220f, 450f)
                lineTo(450f, 450f)
                lineTo(450f, 345f)
                lineTo(220f, 345f)
                lineTo(220f, 450f)
                close()
                moveTo(510f, 450f)
                lineTo(740f, 450f)
                lineTo(740f, 345f)
                lineTo(510f, 345f)
                lineTo(510f, 450f)
                close()
                moveTo(220f, 285f)
                lineTo(450f, 285f)
                lineTo(450f, 180f)
                lineTo(220f, 180f)
                lineTo(220f, 285f)
                close()
                moveTo(510f, 285f)
                lineTo(740f, 285f)
                lineTo(740f, 180f)
                lineTo(510f, 180f)
                lineTo(510f, 285f)
                close()
            }
        }.build()
        return _Rubric!!
    }

@Suppress("ObjectPropertyName")
private var _Rubric: ImageVector? = null
