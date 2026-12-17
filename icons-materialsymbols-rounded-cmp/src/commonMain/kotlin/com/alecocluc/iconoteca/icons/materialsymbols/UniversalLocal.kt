package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.UniversalLocal: ImageVector
    get() {
        if (_UniversalLocal != null) {
            return _UniversalLocal!!
        }
        _UniversalLocal = ImageVector.Builder(
            name = "UniversalLocal",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(449f, 467f)
                quadTo(436f, 454f, 436f, 436f)
                quadTo(436f, 418f, 449f, 405f)
                quadTo(462f, 392f, 480f, 392f)
                quadTo(498f, 392f, 511f, 405f)
                quadTo(524f, 418f, 524f, 436f)
                quadTo(524f, 454f, 511f, 467f)
                quadTo(498f, 480f, 480f, 480f)
                quadTo(462f, 480f, 449f, 467f)
                close()
                moveTo(480.22f, 260f)
                quadTo(411f, 260f, 357.5f, 308.5f)
                quadTo(304f, 357f, 304f, 440f)
                quadTo(304f, 509f, 358f, 575f)
                quadTo(412f, 641f, 460f, 683f)
                quadTo(465f, 687f, 469.81f, 688.5f)
                quadTo(474.63f, 690f, 479.81f, 690f)
                quadTo(485f, 690f, 490f, 688.5f)
                quadTo(495f, 687f, 500f, 683f)
                quadTo(548f, 641f, 602f, 575f)
                quadTo(656f, 509f, 656f, 440f)
                quadTo(656f, 357f, 602.72f, 308.5f)
                quadTo(549.43f, 260f, 480.22f, 260f)
                close()
            }
        }.build()
        return _UniversalLocal!!
    }

@Suppress("ObjectPropertyName")
private var _UniversalLocal: ImageVector? = null
