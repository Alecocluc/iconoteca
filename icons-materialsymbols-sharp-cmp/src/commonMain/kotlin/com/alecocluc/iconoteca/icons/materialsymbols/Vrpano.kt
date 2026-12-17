package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Vrpano: ImageVector
    get() {
        if (_Vrpano != null) {
            return _Vrpano!!
        }
        _Vrpano = ImageVector.Builder(
            name = "Vrpano",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 733f)
                quadTo(222f, 704f, 307.5f, 692f)
                quadTo(393f, 680f, 480f, 680f)
                quadTo(567f, 680f, 652.5f, 692f)
                quadTo(738f, 704f, 820f, 733f)
                lineTo(820f, 228f)
                quadTo(738f, 256f, 652.5f, 268f)
                quadTo(567f, 280f, 480f, 280f)
                quadTo(393f, 280f, 307.5f, 268f)
                quadTo(222f, 256f, 140f, 228f)
                lineTo(140f, 733f)
                close()
                moveTo(80f, 820f)
                lineTo(80f, 140f)
                quadTo(127f, 163f, 235f, 191.5f)
                quadTo(343f, 220f, 480f, 220f)
                quadTo(617f, 220f, 725f, 191.5f)
                quadTo(833f, 163f, 880f, 140f)
                lineTo(880f, 820f)
                quadTo(833f, 797f, 725f, 768.5f)
                quadTo(617f, 740f, 480f, 740f)
                quadTo(343f, 740f, 235f, 768.5f)
                quadTo(127f, 797f, 80f, 820f)
                close()
                moveTo(480f, 480f)
                close()
                moveTo(226f, 618f)
                quadTo(289f, 610f, 352.5f, 605f)
                quadTo(416f, 600f, 480f, 600f)
                quadTo(544f, 600f, 607.5f, 605f)
                quadTo(671f, 610f, 734f, 618f)
                lineTo(568f, 405f)
                lineTo(444f, 564f)
                lineTo(357f, 452f)
                lineTo(226f, 618f)
                close()
            }
        }.build()
        return _Vrpano!!
    }

@Suppress("ObjectPropertyName")
private var _Vrpano: ImageVector? = null
