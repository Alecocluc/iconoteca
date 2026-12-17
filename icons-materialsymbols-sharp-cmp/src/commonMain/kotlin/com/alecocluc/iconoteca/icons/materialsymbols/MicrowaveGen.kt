package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MicrowaveGen: ImageVector
    get() {
        if (_MicrowaveGen != null) {
            return _MicrowaveGen!!
        }
        _MicrowaveGen = ImageVector.Builder(
            name = "MicrowaveGen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(200f, 680f)
                lineTo(600f, 680f)
                lineTo(600f, 280f)
                lineTo(200f, 280f)
                lineTo(200f, 680f)
                close()
                moveTo(260f, 620f)
                lineTo(260f, 340f)
                lineTo(540f, 340f)
                lineTo(540f, 620f)
                lineTo(260f, 620f)
                close()
                moveTo(690f, 340f)
                lineTo(750f, 340f)
                lineTo(750f, 280f)
                lineTo(690f, 280f)
                lineTo(690f, 340f)
                close()
                moveTo(690f, 510f)
                lineTo(750f, 510f)
                lineTo(750f, 450f)
                lineTo(690f, 450f)
                lineTo(690f, 510f)
                close()
                moveTo(690f, 680f)
                lineTo(750f, 680f)
                lineTo(750f, 620f)
                lineTo(690f, 620f)
                lineTo(690f, 680f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _MicrowaveGen!!
    }

@Suppress("ObjectPropertyName")
private var _MicrowaveGen: ImageVector? = null
