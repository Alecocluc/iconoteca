package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.CheckedBag: ImageVector
    get() {
        if (_CheckedBag != null) {
            return _CheckedBag!!
        }
        _CheckedBag = ImageVector.Builder(
            name = "CheckedBag",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(319f, 720f)
                lineTo(319f, 240f)
                lineTo(357f, 240f)
                quadTo(357f, 186f, 393f, 153f)
                quadTo(429f, 120f, 479f, 120f)
                quadTo(529f, 120f, 565f, 153f)
                quadTo(601f, 186f, 601f, 240.49f)
                lineTo(639f, 240.49f)
                lineTo(639f, 720f)
                lineTo(319f, 720f)
                close()
                moveTo(401f, 240f)
                lineTo(557f, 240f)
                quadTo(557f, 206f, 533.5f, 185.5f)
                quadTo(510f, 165f, 479f, 165f)
                quadTo(448f, 165f, 424.5f, 185.5f)
                quadTo(401f, 206f, 401f, 240f)
                close()
                moveTo(684f, 720f)
                lineTo(684f, 240f)
                lineTo(800f, 240f)
                lineTo(800f, 720f)
                lineTo(684f, 720f)
                close()
                moveTo(158f, 720f)
                lineTo(158f, 240f)
                lineTo(274f, 240f)
                lineTo(274f, 720f)
                lineTo(158f, 720f)
                close()
                moveTo(80f, 840f)
                lineTo(80f, 780f)
                lineTo(880f, 780f)
                lineTo(880f, 840f)
                lineTo(80f, 840f)
                close()
            }
        }.build()
        return _CheckedBag!!
    }

@Suppress("ObjectPropertyName")
private var _CheckedBag: ImageVector? = null
