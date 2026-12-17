package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.TrackpadInput2: ImageVector
    get() {
        if (_TrackpadInput2 != null) {
            return _TrackpadInput2!!
        }
        _TrackpadInput2 = ImageVector.Builder(
            name = "TrackpadInput2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 760f)
                lineTo(80f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 360f)
                lineTo(780f, 360f)
                lineTo(780f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 700f)
                lineTo(243f, 700f)
                lineTo(302f, 760f)
                lineTo(80f, 760f)
                close()
                moveTo(553f, 880f)
                quadTo(531f, 880f, 511f, 872f)
                quadTo(491f, 864f, 475f, 848f)
                lineTo(278f, 650f)
                lineTo(330f, 596f)
                lineTo(450f, 630f)
                lineTo(450f, 280f)
                lineTo(510f, 280f)
                lineTo(510f, 560f)
                lineTo(577f, 560f)
                lineTo(577f, 250f)
                lineTo(637f, 250f)
                lineTo(637f, 560f)
                lineTo(703f, 560f)
                lineTo(703f, 478f)
                lineTo(763f, 478f)
                lineTo(763f, 560f)
                lineTo(830f, 560f)
                lineTo(830f, 478f)
                lineTo(890f, 478f)
                lineTo(890f, 730f)
                quadTo(890f, 793f, 846.5f, 836.5f)
                quadTo(803f, 880f, 740f, 880f)
                lineTo(553f, 880f)
                close()
            }
        }.build()
        return _TrackpadInput2!!
    }

@Suppress("ObjectPropertyName")
private var _TrackpadInput2: ImageVector? = null
