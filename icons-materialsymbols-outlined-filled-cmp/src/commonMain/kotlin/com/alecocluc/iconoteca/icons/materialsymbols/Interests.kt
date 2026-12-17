package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Interests: ImageVector
    get() {
        if (_Interests != null) {
            return _Interests!!
        }
        _Interests = ImageVector.Builder(
            name = "Interests",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 440f)
                lineTo(280f, 80f)
                lineTo(480f, 440f)
                lineTo(80f, 440f)
                close()
                moveTo(281f, 840f)
                quadTo(215f, 840f, 168f, 793f)
                quadTo(121f, 746f, 121f, 680f)
                quadTo(121f, 614f, 168f, 567f)
                quadTo(215f, 520f, 281f, 520f)
                quadTo(347f, 520f, 394f, 567f)
                quadTo(441f, 614f, 441f, 680f)
                quadTo(441f, 746f, 394f, 793f)
                quadTo(347f, 840f, 281f, 840f)
                close()
                moveTo(520f, 840f)
                lineTo(520f, 520f)
                lineTo(840f, 520f)
                lineTo(840f, 840f)
                lineTo(520f, 840f)
                close()
                moveTo(680f, 440f)
                quadTo(623f, 392f, 584.5f, 359f)
                quadTo(546f, 326f, 523f, 301f)
                quadTo(500f, 276f, 490f, 254f)
                quadTo(480f, 232f, 480f, 207f)
                quadTo(480f, 162f, 511.5f, 131f)
                quadTo(543f, 100f, 590f, 100f)
                quadTo(616f, 100f, 640f, 112f)
                quadTo(664f, 124f, 680f, 147f)
                quadTo(696f, 124f, 720f, 112f)
                quadTo(744f, 100f, 770f, 100f)
                quadTo(817f, 100f, 848.5f, 131f)
                quadTo(880f, 162f, 880f, 207f)
                quadTo(880f, 232f, 870f, 254f)
                quadTo(860f, 276f, 837f, 301f)
                quadTo(814f, 326f, 775.5f, 359f)
                quadTo(737f, 392f, 680f, 440f)
                close()
            }
        }.build()
        return _Interests!!
    }

@Suppress("ObjectPropertyName")
private var _Interests: ImageVector? = null
