package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.EditLocation: ImageVector
    get() {
        if (_EditLocation != null) {
            return _EditLocation!!
        }
        _EditLocation = ImageVector.Builder(
            name = "EditLocation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(350f, 530f)
                lineTo(394f, 530f)
                lineTo(540f, 383f)
                lineTo(497f, 340f)
                lineTo(350f, 486f)
                lineTo(350f, 530f)
                close()
                moveTo(573f, 350f)
                lineTo(608f, 315f)
                lineTo(565f, 272f)
                lineTo(530f, 307f)
                lineTo(573f, 350f)
                close()
                moveTo(480f, 880f)
                quadTo(319f, 743f, 239.5f, 625.5f)
                quadTo(160f, 508f, 160f, 408f)
                quadTo(160f, 258f, 256.5f, 169f)
                quadTo(353f, 80f, 480f, 80f)
                quadTo(607f, 80f, 703.5f, 169f)
                quadTo(800f, 258f, 800f, 408f)
                quadTo(800f, 508f, 720.5f, 625.5f)
                quadTo(641f, 743f, 480f, 880f)
                close()
            }
        }.build()
        return _EditLocation!!
    }

@Suppress("ObjectPropertyName")
private var _EditLocation: ImageVector? = null
