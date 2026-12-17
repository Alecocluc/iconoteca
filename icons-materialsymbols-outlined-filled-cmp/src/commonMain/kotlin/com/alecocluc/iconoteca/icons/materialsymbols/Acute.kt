package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Acute: ImageVector
    get() {
        if (_Acute != null) {
            return _Acute!!
        }
        _Acute = ImageVector.Builder(
            name = "Acute",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(600f, 800f)
                quadTo(466f, 800f, 373f, 707f)
                quadTo(280f, 614f, 280f, 480f)
                quadTo(280f, 346f, 373f, 253f)
                quadTo(466f, 160f, 600f, 160f)
                quadTo(734f, 160f, 827f, 253f)
                quadTo(920f, 346f, 920f, 480f)
                quadTo(920f, 614f, 827f, 707f)
                quadTo(734f, 800f, 600f, 800f)
                close()
                moveTo(702f, 623f)
                lineTo(744f, 581f)
                lineTo(630f, 467f)
                lineTo(630f, 320f)
                lineTo(570f, 320f)
                lineTo(570f, 492f)
                lineTo(702f, 623f)
                close()
                moveTo(80f, 350f)
                lineTo(80f, 290f)
                lineTo(240f, 290f)
                lineTo(240f, 350f)
                lineTo(80f, 350f)
                close()
                moveTo(40f, 510f)
                lineTo(40f, 450f)
                lineTo(240f, 450f)
                lineTo(240f, 510f)
                lineTo(40f, 510f)
                close()
                moveTo(80f, 670f)
                lineTo(80f, 610f)
                lineTo(240f, 610f)
                lineTo(240f, 670f)
                lineTo(80f, 670f)
                close()
            }
        }.build()
        return _Acute!!
    }

@Suppress("ObjectPropertyName")
private var _Acute: ImageVector? = null
