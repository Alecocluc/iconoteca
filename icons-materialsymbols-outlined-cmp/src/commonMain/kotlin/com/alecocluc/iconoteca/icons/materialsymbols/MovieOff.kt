package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MovieOff: ImageVector
    get() {
        if (_MovieOff != null) {
            return _MovieOff!!
        }
        _MovieOff = ImageVector.Builder(
            name = "MovieOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 195f, 97.5f, 177.5f)
                quadTo(115f, 160f, 140f, 160f)
                lineTo(160f, 160f)
                lineTo(372f, 372f)
                lineTo(140f, 372f)
                lineTo(140f, 740f)
                lineTo(740f, 740f)
                lineTo(800f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(865f, 779f)
                lineTo(820f, 734f)
                lineTo(820f, 372f)
                lineTo(458f, 372f)
                lineTo(246f, 160f)
                lineTo(324f, 160f)
                lineTo(398f, 312f)
                lineTo(528f, 312f)
                lineTo(454f, 160f)
                lineTo(584f, 160f)
                lineTo(658f, 312f)
                lineTo(788f, 312f)
                lineTo(714f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 751f, 876f, 761f)
                quadTo(872f, 771f, 865f, 779f)
                close()
                moveTo(813f, 899f)
                lineTo(61f, 147f)
                lineTo(104f, 104f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                close()
                moveTo(470f, 556f)
                close()
                moveTo(639f, 553f)
                close()
            }
        }.build()
        return _MovieOff!!
    }

@Suppress("ObjectPropertyName")
private var _MovieOff: ImageVector? = null
