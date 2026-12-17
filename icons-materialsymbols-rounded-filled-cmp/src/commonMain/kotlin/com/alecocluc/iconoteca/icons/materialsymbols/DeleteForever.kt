package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.DeleteForever: ImageVector
    get() {
        if (_DeleteForever != null) {
            return _DeleteForever!!
        }
        _DeleteForever = ImageVector.Builder(
            name = "DeleteForever",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(261f, 840f)
                quadTo(236f, 840f, 218.5f, 822.5f)
                quadTo(201f, 805f, 201f, 780f)
                lineTo(201f, 210f)
                lineTo(190f, 210f)
                quadTo(177f, 210f, 168.5f, 201.5f)
                quadTo(160f, 193f, 160f, 180f)
                quadTo(160f, 167f, 168.5f, 158.5f)
                quadTo(177f, 150f, 190f, 150f)
                lineTo(348f, 150f)
                quadTo(348f, 137f, 356.5f, 128.5f)
                quadTo(365f, 120f, 378f, 120f)
                lineTo(582f, 120f)
                quadTo(595f, 120f, 603.5f, 128.5f)
                quadTo(612f, 137f, 612f, 150f)
                lineTo(770f, 150f)
                quadTo(783f, 150f, 791.5f, 158.5f)
                quadTo(800f, 167f, 800f, 180f)
                quadTo(800f, 193f, 791.5f, 201.5f)
                quadTo(783f, 210f, 770f, 210f)
                lineTo(759f, 210f)
                lineTo(759f, 780f)
                quadTo(759f, 805f, 741.5f, 822.5f)
                quadTo(724f, 840f, 699f, 840f)
                lineTo(261f, 840f)
                close()
                moveTo(480f, 540f)
                lineTo(576f, 637f)
                quadTo(586f, 647f, 600f, 647.5f)
                quadTo(614f, 648f, 624f, 637f)
                quadTo(634f, 627f, 634f, 613.5f)
                quadTo(634f, 600f, 624f, 590f)
                lineTo(528f, 492f)
                lineTo(624f, 394f)
                quadTo(634f, 384f, 634f, 370.5f)
                quadTo(634f, 357f, 624f, 347f)
                quadTo(614f, 337f, 600f, 337f)
                quadTo(586f, 337f, 576f, 347f)
                lineTo(480f, 444f)
                lineTo(385f, 347f)
                quadTo(375f, 337f, 361f, 337f)
                quadTo(347f, 337f, 337f, 347f)
                quadTo(327f, 357f, 327f, 371f)
                quadTo(327f, 385f, 337f, 395f)
                lineTo(433f, 492f)
                lineTo(337f, 589f)
                quadTo(327f, 599f, 327f, 613f)
                quadTo(327f, 627f, 337f, 637f)
                quadTo(347f, 647f, 361f, 647f)
                quadTo(375f, 647f, 385f, 637f)
                lineTo(480f, 540f)
                close()
            }
        }.build()
        return _DeleteForever!!
    }

@Suppress("ObjectPropertyName")
private var _DeleteForever: ImageVector? = null
