package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Weekend: ImageVector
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
                moveTo(40f, 800f)
                lineTo(40f, 351f)
                lineTo(152f, 351f)
                lineTo(152f, 160f)
                lineTo(808f, 160f)
                lineTo(808f, 351f)
                lineTo(920f, 351f)
                lineTo(920f, 800f)
                lineTo(40f, 800f)
                close()
                moveTo(242f, 571f)
                lineTo(718f, 571f)
                lineTo(718f, 351f)
                lineTo(748f, 351f)
                lineTo(748f, 220f)
                lineTo(212f, 220f)
                lineTo(212f, 351f)
                lineTo(242f, 351f)
                lineTo(242f, 571f)
                close()
                moveTo(100f, 740f)
                lineTo(860f, 740f)
                lineTo(860f, 406f)
                lineTo(778f, 406f)
                lineTo(778f, 631f)
                lineTo(182f, 631f)
                lineTo(182f, 406f)
                lineTo(100f, 406f)
                lineTo(100f, 740f)
                close()
                moveTo(480f, 631f)
                close()
                moveTo(480f, 571f)
                close()
                moveTo(480f, 631f)
                close()
            }
        }.build()
        return _Weekend!!
    }

@Suppress("ObjectPropertyName")
private var _Weekend: ImageVector? = null
