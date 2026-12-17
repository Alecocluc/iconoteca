package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Person4: ImageVector
    get() {
        if (_Person4 != null) {
            return _Person4!!
        }
        _Person4 = ImageVector.Builder(
            name = "Person4",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(367f, 473f)
                quadTo(320f, 426f, 320f, 360f)
                lineTo(320f, 220f)
                quadTo(320f, 195f, 337.5f, 177.5f)
                quadTo(355f, 160f, 380f, 160f)
                quadTo(395f, 160f, 408.5f, 167f)
                quadTo(422f, 174f, 430f, 187f)
                quadTo(438f, 174f, 451.5f, 167f)
                quadTo(465f, 160f, 480f, 160f)
                quadTo(495f, 160f, 508.5f, 167f)
                quadTo(522f, 174f, 530f, 187f)
                quadTo(538f, 174f, 551.5f, 167f)
                quadTo(565f, 160f, 580f, 160f)
                quadTo(605f, 160f, 622.5f, 177.5f)
                quadTo(640f, 195f, 640f, 220f)
                lineTo(640f, 360f)
                quadTo(640f, 426f, 593f, 473f)
                quadTo(546f, 520f, 480f, 520f)
                quadTo(414f, 520f, 367f, 473f)
                close()
                moveTo(160f, 780f)
                lineTo(160f, 746f)
                quadTo(160f, 708f, 179f, 681f)
                quadTo(198f, 654f, 228f, 640f)
                quadTo(295f, 610f, 356.5f, 595f)
                quadTo(418f, 580f, 480f, 580f)
                quadTo(542f, 580f, 603f, 595.5f)
                quadTo(664f, 611f, 731f, 640f)
                quadTo(762f, 654f, 781f, 681f)
                quadTo(800f, 708f, 800f, 746f)
                lineTo(800f, 780f)
                quadTo(800f, 805f, 782.5f, 822.5f)
                quadTo(765f, 840f, 740f, 840f)
                lineTo(220f, 840f)
                quadTo(195f, 840f, 177.5f, 822.5f)
                quadTo(160f, 805f, 160f, 780f)
                close()
            }
        }.build()
        return _Person4!!
    }

@Suppress("ObjectPropertyName")
private var _Person4: ImageVector? = null
