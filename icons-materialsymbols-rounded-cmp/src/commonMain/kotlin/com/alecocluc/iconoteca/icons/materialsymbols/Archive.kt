package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Archive: ImageVector
    get() {
        if (_Archive != null) {
            return _Archive!!
        }
        _Archive = ImageVector.Builder(
            name = "Archive",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(458.5f, 387.62f)
                quadTo(450f, 396.25f, 450f, 409f)
                lineTo(450f, 580f)
                lineTo(384f, 514f)
                quadTo(376.18f, 506f, 364.09f, 506f)
                quadTo(352f, 506f, 344f, 513.86f)
                quadTo(336f, 521.71f, 336f, 533.86f)
                quadTo(336f, 546f, 344f, 554f)
                lineTo(459f, 669f)
                quadTo(468f, 678f, 480f, 678f)
                quadTo(492f, 678f, 501f, 669f)
                lineTo(616f, 554f)
                quadTo(624f, 546.18f, 624f, 534.09f)
                quadTo(624f, 522f, 616.14f, 514f)
                quadTo(608.29f, 506f, 596.14f, 506f)
                quadTo(584f, 506f, 576f, 514f)
                lineTo(510f, 580f)
                lineTo(510f, 409f)
                quadTo(510f, 396.25f, 501.32f, 387.62f)
                quadTo(492.65f, 379f, 479.82f, 379f)
                quadTo(467f, 379f, 458.5f, 387.62f)
                close()
                moveTo(180f, 286f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 286f)
                lineTo(180f, 286f)
                close()
                moveTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 251f)
                quadTo(120f, 241.12f, 123f, 231.94f)
                quadTo(126f, 222.76f, 132f, 215f)
                lineTo(184f, 144f)
                quadTo(192f, 133f, 204.94f, 126.5f)
                quadTo(217.88f, 120f, 232f, 120f)
                lineTo(727f, 120f)
                quadTo(741.12f, 120f, 754.06f, 126.5f)
                quadTo(767f, 133f, 775f, 144f)
                lineTo(828f, 215f)
                quadTo(834f, 222.76f, 837f, 231.94f)
                quadTo(840f, 241.12f, 840f, 251f)
                lineTo(840f, 780f)
                quadTo(840f, 804.75f, 822.38f, 822.37f)
                quadTo(804.75f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(197f, 226f)
                lineTo(762f, 226f)
                lineTo(725.59f, 180f)
                lineTo(233f, 180f)
                lineTo(197f, 226f)
                close()
                moveTo(480f, 533f)
                close()
            }
        }.build()
        return _Archive!!
    }

@Suppress("ObjectPropertyName")
private var _Archive: ImageVector? = null
