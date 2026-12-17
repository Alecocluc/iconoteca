package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ForYou: ImageVector
    get() {
        if (_ForYou != null) {
            return _ForYou!!
        }
        _ForYou = ImageVector.Builder(
            name = "ForYou",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(648.5f, 468f)
                quadTo(734f, 455f, 800f, 427f)
                lineTo(800f, 815f)
                quadTo(738f, 844f, 650.5f, 862f)
                quadTo(563f, 880f, 480f, 880f)
                quadTo(397f, 880f, 309.5f, 862f)
                quadTo(222f, 844f, 160f, 815f)
                lineTo(160f, 427f)
                quadTo(226f, 455f, 311.5f, 468f)
                quadTo(397f, 481f, 480f, 481f)
                quadTo(563f, 481f, 648.5f, 468f)
                close()
                moveTo(740f, 770f)
                lineTo(740f, 507f)
                quadTo(687f, 521f, 615.5f, 531f)
                quadTo(544f, 541f, 480f, 541f)
                quadTo(416f, 541f, 344.5f, 531f)
                quadTo(273f, 521f, 220f, 507f)
                lineTo(220f, 770f)
                quadTo(269f, 790f, 343.5f, 805f)
                quadTo(418f, 820f, 480f, 820f)
                quadTo(542f, 820f, 616.5f, 805f)
                quadTo(691f, 790f, 740f, 770f)
                close()
                moveTo(589.5f, 124.5f)
                quadTo(634f, 169f, 634f, 234f)
                quadTo(634f, 299f, 589.5f, 343.5f)
                quadTo(545f, 388f, 480f, 388f)
                quadTo(415f, 388f, 370.5f, 343.5f)
                quadTo(326f, 299f, 326f, 234f)
                quadTo(326f, 169f, 370.5f, 124.5f)
                quadTo(415f, 80f, 480f, 80f)
                quadTo(545f, 80f, 589.5f, 124.5f)
                close()
                moveTo(546.5f, 300.5f)
                quadTo(574f, 273f, 574f, 234f)
                quadTo(574f, 195f, 546.5f, 167.5f)
                quadTo(519f, 140f, 480f, 140f)
                quadTo(441f, 140f, 413.5f, 167.5f)
                quadTo(386f, 195f, 386f, 234f)
                quadTo(386f, 273f, 413.5f, 300.5f)
                quadTo(441f, 328f, 480f, 328f)
                quadTo(519f, 328f, 546.5f, 300.5f)
                close()
                moveTo(480f, 218f)
                close()
                moveTo(480f, 663f)
                close()
            }
        }.build()
        return _ForYou!!
    }

@Suppress("ObjectPropertyName")
private var _ForYou: ImageVector? = null
