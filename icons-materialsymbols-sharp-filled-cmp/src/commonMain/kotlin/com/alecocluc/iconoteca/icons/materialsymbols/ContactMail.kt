package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ContactMail: ImageVector
    get() {
        if (_ContactMail != null) {
            return _ContactMail!!
        }
        _ContactMail = ImageVector.Builder(
            name = "ContactMail",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(562f, 436f)
                lineTo(830f, 436f)
                lineTo(830f, 250f)
                lineTo(562f, 250f)
                lineTo(562f, 436f)
                close()
                moveTo(697f, 399f)
                lineTo(592f, 320f)
                lineTo(592f, 280f)
                lineTo(696f, 359f)
                lineTo(800f, 280f)
                lineTo(800f, 320f)
                lineTo(697f, 399f)
                close()
                moveTo(-1f, 840f)
                lineTo(-1f, 120f)
                lineTo(960f, 120f)
                lineTo(960f, 840f)
                lineTo(-1f, 840f)
                close()
                moveTo(414f, 525f)
                quadTo(449f, 490f, 449f, 440f)
                quadTo(449f, 390f, 414f, 355f)
                quadTo(379f, 320f, 329f, 320f)
                quadTo(279f, 320f, 244f, 355f)
                quadTo(209f, 390f, 209f, 440f)
                quadTo(209f, 490f, 244f, 525f)
                quadTo(279f, 560f, 329f, 560f)
                quadTo(379f, 560f, 414f, 525f)
                close()
                moveTo(66f, 780f)
                lineTo(591f, 780f)
                quadTo(546f, 711f, 478f, 671f)
                quadTo(410f, 631f, 329.38f, 631f)
                quadTo(248.75f, 631f, 179.38f, 671f)
                quadTo(110f, 711f, 66f, 780f)
                close()
            }
        }.build()
        return _ContactMail!!
    }

@Suppress("ObjectPropertyName")
private var _ContactMail: ImageVector? = null
