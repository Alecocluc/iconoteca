package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PowerSettingsNew: ImageVector
    get() {
        if (_PowerSettingsNew != null) {
            return _PowerSettingsNew!!
        }
        _PowerSettingsNew = ImageVector.Builder(
            name = "PowerSettingsNew",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 405f, 106f, 338f)
                quadTo(132f, 271f, 178f, 218f)
                quadTo(187f, 207f, 199f, 207.5f)
                quadTo(211f, 208f, 219f, 216f)
                quadTo(227f, 224f, 229.5f, 236f)
                quadTo(232f, 248f, 221f, 260f)
                quadTo(183f, 305f, 161.5f, 361f)
                quadTo(140f, 417f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480f, 820f)
                quadTo(622f, 820f, 721f, 720.5f)
                quadTo(820f, 621f, 820f, 480f)
                quadTo(820f, 417f, 799f, 361f)
                quadTo(778f, 305f, 740f, 260f)
                quadTo(729f, 248f, 731f, 236f)
                quadTo(733f, 224f, 741f, 216f)
                quadTo(749f, 208f, 761f, 207.5f)
                quadTo(773f, 207f, 782f, 218f)
                quadTo(828f, 271f, 854f, 338f)
                quadTo(880f, 405f, 880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 763f, 762.5f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
                moveTo(458.5f, 511.5f)
                quadTo(450f, 503f, 450f, 490f)
                lineTo(450f, 110f)
                quadTo(450f, 97f, 458.5f, 88.5f)
                quadTo(467f, 80f, 480f, 80f)
                quadTo(493f, 80f, 501.5f, 88.5f)
                quadTo(510f, 97f, 510f, 110f)
                lineTo(510f, 490f)
                quadTo(510f, 503f, 501.5f, 511.5f)
                quadTo(493f, 520f, 480f, 520f)
                quadTo(467f, 520f, 458.5f, 511.5f)
                close()
            }
        }.build()
        return _PowerSettingsNew!!
    }

@Suppress("ObjectPropertyName")
private var _PowerSettingsNew: ImageVector? = null
