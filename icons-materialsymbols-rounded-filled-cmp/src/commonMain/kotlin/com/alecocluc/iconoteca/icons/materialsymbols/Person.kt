package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Person: ImageVector
    get() {
        if (_Person != null) {
            return _Person!!
        }
        _Person = ImageVector.Builder(
            name = "Person",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(372f, 437f)
                quadTo(330f, 395f, 330f, 329f)
                quadTo(330f, 263f, 372f, 221f)
                quadTo(414f, 179f, 480f, 179f)
                quadTo(546f, 179f, 588f, 221f)
                quadTo(630f, 263f, 630f, 329f)
                quadTo(630f, 395f, 588f, 437f)
                quadTo(546f, 479f, 480f, 479f)
                quadTo(414f, 479f, 372f, 437f)
                close()
                moveTo(160f, 740f)
                lineTo(160f, 706f)
                quadTo(160f, 668f, 179f, 641f)
                quadTo(198f, 614f, 228f, 600f)
                quadTo(295f, 570f, 356.5f, 555f)
                quadTo(418f, 540f, 480f, 540f)
                quadTo(542f, 540f, 603f, 555.5f)
                quadTo(664f, 571f, 731f, 600f)
                quadTo(762f, 614f, 781f, 641f)
                quadTo(800f, 668f, 800f, 706f)
                lineTo(800f, 740f)
                quadTo(800f, 765f, 782.5f, 782.5f)
                quadTo(765f, 800f, 740f, 800f)
                lineTo(220f, 800f)
                quadTo(195f, 800f, 177.5f, 782.5f)
                quadTo(160f, 765f, 160f, 740f)
                close()
            }
        }.build()
        return _Person!!
    }

@Suppress("ObjectPropertyName")
private var _Person: ImageVector? = null
