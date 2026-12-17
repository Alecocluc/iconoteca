package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Weekend: ImageVector
    get() {
        if (_Weekend != null) {
            return _Weekend!!
        }
        _Weekend = ImageVector.Builder(
            name = "Weekend",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(242f, 571f)
                lineTo(242f, 351f)
                lineTo(152f, 351f)
                lineTo(152f, 160f)
                lineTo(808f, 160f)
                lineTo(808f, 351f)
                lineTo(718f, 351f)
                lineTo(718f, 571f)
                lineTo(242f, 571f)
                close()
                moveTo(40f, 800f)
                lineTo(40f, 411f)
                lineTo(182f, 411f)
                lineTo(182f, 631f)
                lineTo(778f, 631f)
                lineTo(778f, 411f)
                lineTo(920f, 411f)
                lineTo(920f, 800f)
                lineTo(40f, 800f)
                close()
            }
        }.build()
        return _Weekend!!
    }

@Suppress("ObjectPropertyName")
private var _Weekend: ImageVector? = null
