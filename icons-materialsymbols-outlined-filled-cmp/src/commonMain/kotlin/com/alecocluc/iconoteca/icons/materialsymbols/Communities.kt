package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Communities: ImageVector
    get() {
        if (_Communities != null) {
            return _Communities!!
        }
        _Communities = ImageVector.Builder(
            name = "Communities",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(358f, 641f)
                quadTo(389f, 641f, 411f, 619.5f)
                quadTo(433f, 598f, 433f, 567f)
                quadTo(433f, 536f, 411f, 514.5f)
                quadTo(389f, 493f, 358f, 493f)
                quadTo(328f, 493f, 306.5f, 514.5f)
                quadTo(285f, 536f, 285f, 567f)
                quadTo(285f, 598f, 306.5f, 619.5f)
                quadTo(328f, 641f, 358f, 641f)
                close()
                moveTo(654.5f, 619.5f)
                quadTo(676f, 598f, 676f, 567f)
                quadTo(676f, 536f, 654.5f, 514.5f)
                quadTo(633f, 493f, 602f, 493f)
                quadTo(571f, 493f, 549.5f, 514.5f)
                quadTo(528f, 536f, 528f, 567f)
                quadTo(528f, 598f, 549.5f, 619.5f)
                quadTo(571f, 641f, 602f, 641f)
                quadTo(633f, 641f, 654.5f, 619.5f)
                close()
                moveTo(533f, 405f)
                quadTo(555f, 383f, 555f, 352f)
                quadTo(555f, 321f, 533f, 300f)
                quadTo(511f, 279f, 480f, 279f)
                quadTo(450f, 279f, 428.5f, 300.5f)
                quadTo(407f, 322f, 407f, 352f)
                quadTo(407f, 383f, 428f, 405f)
                quadTo(449f, 427f, 480f, 427f)
                quadTo(511f, 427f, 533f, 405f)
                close()
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 325f, 111.5f)
                quadTo(398f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 763f, 762.5f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
            }
        }.build()
        return _Communities!!
    }

@Suppress("ObjectPropertyName")
private var _Communities: ImageVector? = null
