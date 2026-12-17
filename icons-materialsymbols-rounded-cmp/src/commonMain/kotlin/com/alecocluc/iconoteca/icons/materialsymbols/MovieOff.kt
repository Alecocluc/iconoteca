package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MovieOff: ImageVector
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
                quadTo(80f, 195.25f, 97.63f, 177.62f)
                quadTo(115.25f, 160f, 140f, 160f)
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
                lineTo(382f, 279f)
                quadTo(390f, 294f, 404f, 303f)
                quadTo(418f, 312f, 435f, 312f)
                quadTo(467.46f, 312f, 484.23f, 284.5f)
                quadTo(501f, 257f, 487f, 228f)
                lineTo(454f, 160f)
                lineTo(584f, 160f)
                lineTo(642f, 279f)
                quadTo(649.73f, 294.4f, 664.08f, 303.2f)
                quadTo(678.44f, 312f, 695f, 312f)
                quadTo(727.5f, 312f, 744.25f, 284.54f)
                quadTo(761f, 257.08f, 747f, 228f)
                lineTo(714f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740.16f)
                quadTo(880f, 751f, 876f, 761f)
                quadTo(872f, 771f, 865f, 779f)
                close()
                moveTo(792f, 877f)
                lineTo(82f, 168f)
                quadTo(73f, 158.93f, 73f, 146.47f)
                quadTo(73f, 134f, 82.05f, 125f)
                quadTo(91.11f, 116f, 103.55f, 116f)
                quadTo(116f, 116f, 125f, 125f)
                lineTo(835f, 835f)
                quadTo(844f, 844f, 844f, 856f)
                quadTo(844f, 868f, 834.95f, 877f)
                quadTo(825.89f, 886f, 813.45f, 886f)
                quadTo(801f, 886f, 792f, 877f)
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
