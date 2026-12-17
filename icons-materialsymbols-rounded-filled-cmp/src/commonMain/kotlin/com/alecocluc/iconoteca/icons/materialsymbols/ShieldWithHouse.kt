package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ShieldWithHouse: ImageVector
    get() {
        if (_ShieldWithHouse != null) {
            return _ShieldWithHouse!!
        }
        _ShieldWithHouse = ImageVector.Builder(
            name = "ShieldWithHouse",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(410f, 640f)
                quadTo(410f, 627f, 418.5f, 618.5f)
                quadTo(427f, 610f, 440f, 610f)
                lineTo(520f, 610f)
                quadTo(533f, 610f, 541.5f, 618.5f)
                quadTo(550f, 627f, 550f, 640f)
                lineTo(550f, 827f)
                quadTo(550f, 836f, 558f, 840.5f)
                quadTo(566f, 845f, 574f, 841f)
                quadTo(646f, 802f, 698.5f, 738.5f)
                quadTo(751f, 675f, 774f, 596f)
                lineTo(480f, 368f)
                lineTo(186f, 595f)
                quadTo(209f, 673f, 260.5f, 736.5f)
                quadTo(312f, 800f, 384f, 839f)
                quadTo(393f, 844f, 401.5f, 838.5f)
                quadTo(410f, 833f, 410f, 823f)
                lineTo(410f, 640f)
                close()
                moveTo(160f, 241f)
                lineTo(160f, 437f)
                quadTo(160f, 459f, 162.5f, 485.5f)
                quadTo(165f, 512f, 170f, 533f)
                lineTo(443f, 321f)
                quadTo(460f, 308f, 480f, 308f)
                quadTo(500f, 308f, 517f, 321f)
                lineTo(790f, 533f)
                quadTo(795f, 512f, 797.5f, 485.5f)
                quadTo(800f, 459f, 800f, 437f)
                lineTo(800f, 241f)
                quadTo(800f, 222f, 789f, 206.5f)
                quadTo(778f, 191f, 761f, 184f)
                lineTo(501f, 87f)
                quadTo(490f, 83f, 480f, 83f)
                quadTo(470f, 83f, 459f, 87f)
                lineTo(199f, 184f)
                quadTo(182f, 191f, 171f, 206.5f)
                quadTo(160f, 222f, 160f, 241f)
                close()
            }
        }.build()
        return _ShieldWithHouse!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldWithHouse: ImageVector? = null
