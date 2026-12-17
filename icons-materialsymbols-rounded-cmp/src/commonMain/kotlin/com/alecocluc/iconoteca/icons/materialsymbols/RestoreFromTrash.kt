package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.RestoreFromTrash: ImageVector
    get() {
        if (_RestoreFromTrash != null) {
            return _RestoreFromTrash!!
        }
        _RestoreFromTrash = ImageVector.Builder(
            name = "RestoreFromTrash",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(261f, 840f)
                quadTo(236.25f, 840f, 218.63f, 822.37f)
                quadTo(201f, 804.75f, 201f, 780f)
                lineTo(201f, 210f)
                lineTo(190f, 210f)
                quadTo(177.25f, 210f, 168.63f, 201.32f)
                quadTo(160f, 192.65f, 160f, 179.82f)
                quadTo(160f, 167f, 168.63f, 158.5f)
                quadTo(177.25f, 150f, 190f, 150f)
                lineTo(348f, 150f)
                quadTo(348f, 137f, 356.63f, 128.5f)
                quadTo(365.25f, 120f, 378f, 120f)
                lineTo(582f, 120f)
                quadTo(594.75f, 120f, 603.38f, 128.62f)
                quadTo(612f, 137.25f, 612f, 150f)
                lineTo(770f, 150f)
                quadTo(782.75f, 150f, 791.38f, 158.68f)
                quadTo(800f, 167.35f, 800f, 180.18f)
                quadTo(800f, 193f, 791.38f, 201.5f)
                quadTo(782.75f, 210f, 770f, 210f)
                lineTo(759f, 210f)
                lineTo(759f, 780f)
                quadTo(759f, 804.75f, 741.38f, 822.37f)
                quadTo(723.75f, 840f, 699f, 840f)
                lineTo(261f, 840f)
                close()
                moveTo(699f, 210f)
                lineTo(261f, 210f)
                lineTo(261f, 780f)
                lineTo(699f, 780f)
                lineTo(699f, 210f)
                close()
                moveTo(261f, 210f)
                lineTo(261f, 780f)
                lineTo(261f, 210f)
                close()
                moveTo(450f, 425f)
                lineTo(450f, 591f)
                quadTo(450f, 603.75f, 458.68f, 612.37f)
                quadTo(467.35f, 621f, 480.18f, 621f)
                quadTo(493f, 621f, 501.5f, 612.37f)
                quadTo(510f, 603.75f, 510f, 591f)
                lineTo(510f, 425f)
                lineTo(569f, 488f)
                quadTo(577.5f, 497f, 590.25f, 497f)
                quadTo(603f, 497f, 612f, 488f)
                quadTo(621f, 479f, 621f, 467f)
                quadTo(621f, 455f, 612f, 446f)
                lineTo(501f, 334f)
                quadTo(492f, 325f, 480f, 325f)
                quadTo(468f, 325f, 459f, 334f)
                lineTo(348f, 446f)
                quadTo(340f, 455f, 339.5f, 467.1f)
                quadTo(339f, 479.2f, 348f, 488f)
                quadTo(357f, 497f, 369.5f, 496.5f)
                quadTo(382f, 496f, 391f, 487f)
                lineTo(450f, 425f)
                close()
            }
        }.build()
        return _RestoreFromTrash!!
    }

@Suppress("ObjectPropertyName")
private var _RestoreFromTrash: ImageVector? = null
