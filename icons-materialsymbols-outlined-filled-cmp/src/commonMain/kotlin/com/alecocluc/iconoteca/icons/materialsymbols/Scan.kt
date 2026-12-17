package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Scan: ImageVector
    get() {
        if (_Scan != null) {
            return _Scan!!
        }
        _Scan = ImageVector.Builder(
            name = "Scan",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(551f, 326f)
                lineTo(740f, 326f)
                lineTo(551f, 140f)
                lineTo(551f, 326f)
                close()
                moveTo(220f, 880f)
                quadTo(195f, 880f, 177.5f, 862.5f)
                quadTo(160f, 845f, 160f, 820f)
                lineTo(160f, 650f)
                lineTo(800f, 650f)
                lineTo(800f, 820f)
                quadTo(800f, 845f, 782.5f, 862.5f)
                quadTo(765f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(40f, 590f)
                lineTo(40f, 530f)
                lineTo(920f, 530f)
                lineTo(920f, 590f)
                lineTo(40f, 590f)
                close()
                moveTo(160f, 470f)
                lineTo(160f, 140f)
                quadTo(160f, 115f, 177.5f, 97.5f)
                quadTo(195f, 80f, 220f, 80f)
                lineTo(581f, 80f)
                lineTo(800f, 299f)
                lineTo(800f, 470f)
                lineTo(160f, 470f)
                close()
            }
        }.build()
        return _Scan!!
    }

@Suppress("ObjectPropertyName")
private var _Scan: ImageVector? = null
