package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Iron: ImageVector
    get() {
        if (_Iron != null) {
            return _Iron!!
        }
        _Iron = ImageVector.Builder(
            name = "Iron",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 660f)
                lineTo(620f, 660f)
                lineTo(620f, 500f)
                lineTo(240f, 500f)
                quadTo(198f, 500f, 169f, 529f)
                quadTo(140f, 558f, 140f, 600f)
                lineTo(140f, 660f)
                close()
                moveTo(620f, 660f)
                lineTo(620f, 500f)
                lineTo(620f, 660f)
                close()
                moveTo(850f, 240f)
                quadTo(862.75f, 240f, 871.38f, 248.68f)
                quadTo(880f, 257.35f, 880f, 270.18f)
                quadTo(880f, 283f, 871.38f, 291.5f)
                quadTo(862.75f, 300f, 850f, 300f)
                quadTo(828.75f, 300f, 814.38f, 314.37f)
                quadTo(800f, 328.75f, 800f, 350f)
                lineTo(800f, 520f)
                quadTo(800f, 568f, 764.5f, 599f)
                quadTo(729f, 630f, 680f, 630f)
                lineTo(680f, 690f)
                quadTo(680f, 702.75f, 671.38f, 711.37f)
                quadTo(662.75f, 720f, 650f, 720f)
                lineTo(110f, 720f)
                quadTo(97.25f, 720f, 88.63f, 711.37f)
                quadTo(80f, 702.75f, 80f, 690f)
                lineTo(80f, 600f)
                quadTo(80f, 534f, 127f, 487f)
                quadTo(174f, 440f, 240f, 440f)
                lineTo(620f, 440f)
                lineTo(620f, 390.18f)
                quadTo(620f, 369f, 605.63f, 354.5f)
                quadTo(591.25f, 340f, 570f, 340f)
                lineTo(391f, 340f)
                quadTo(380f, 340f, 371.5f, 343.5f)
                quadTo(363f, 347f, 356f, 354f)
                quadTo(351f, 359f, 346f, 361.5f)
                quadTo(341f, 364f, 334f, 364f)
                quadTo(320.83f, 364f, 311.91f, 355.09f)
                quadTo(303f, 346.17f, 303f, 333f)
                quadTo(303f, 326f, 305.5f, 321f)
                quadTo(308f, 316f, 313f, 311f)
                quadTo(328f, 297f, 347.6f, 288.5f)
                quadTo(367.21f, 280f, 390f, 280f)
                lineTo(570f, 280f)
                quadTo(615.83f, 280f, 647.92f, 312.08f)
                quadTo(680f, 344.17f, 680f, 390f)
                lineTo(680f, 570f)
                quadTo(703f, 570f, 721.5f, 556.5f)
                quadTo(740f, 543f, 740f, 520f)
                lineTo(740f, 350f)
                quadTo(740f, 304.17f, 772.08f, 272.08f)
                quadTo(804.17f, 240f, 850f, 240f)
                close()
            }
        }.build()
        return _Iron!!
    }

@Suppress("ObjectPropertyName")
private var _Iron: ImageVector? = null
