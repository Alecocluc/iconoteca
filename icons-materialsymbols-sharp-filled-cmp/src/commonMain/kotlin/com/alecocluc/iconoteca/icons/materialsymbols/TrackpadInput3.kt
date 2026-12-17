package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.TrackpadInput3: ImageVector
    get() {
        if (_TrackpadInput3 != null) {
            return _TrackpadInput3!!
        }
        _TrackpadInput3 = ImageVector.Builder(
            name = "TrackpadInput3",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(507f, 880f)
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
                lineTo(703f, 310f)
                lineTo(763f, 310f)
                lineTo(763f, 560f)
                lineTo(830f, 560f)
                lineTo(830f, 530f)
                lineTo(890f, 530f)
                lineTo(890f, 730f)
                quadTo(890f, 793f, 846.5f, 836.5f)
                quadTo(803f, 880f, 740f, 880f)
                lineTo(507f, 880f)
                close()
                moveTo(80f, 760f)
                lineTo(80f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 700f)
                lineTo(243f, 700f)
                lineTo(302f, 760f)
                lineTo(80f, 760f)
                close()
            }
        }.build()
        return _TrackpadInput3!!
    }

@Suppress("ObjectPropertyName")
private var _TrackpadInput3: ImageVector? = null
