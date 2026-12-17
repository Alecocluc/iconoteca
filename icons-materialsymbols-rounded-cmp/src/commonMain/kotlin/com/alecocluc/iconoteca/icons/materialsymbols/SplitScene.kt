package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SplitScene: ImageVector
    get() {
        if (_SplitScene != null) {
            return _SplitScene!!
        }
        _SplitScene = ImageVector.Builder(
            name = "SplitScene",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 800f)
                quadTo(156f, 800f, 138f, 782f)
                quadTo(120f, 764f, 120f, 740f)
                lineTo(120f, 220f)
                quadTo(120f, 196f, 138f, 178f)
                quadTo(156f, 160f, 180f, 160f)
                lineTo(360f, 160f)
                quadTo(372.75f, 160f, 381.38f, 168.68f)
                quadTo(390f, 177.35f, 390f, 190.18f)
                quadTo(390f, 203f, 381.38f, 211.5f)
                quadTo(372.75f, 220f, 360f, 220f)
                lineTo(180f, 220f)
                lineTo(180f, 740f)
                lineTo(360f, 740f)
                quadTo(372.75f, 740f, 381.38f, 748.68f)
                quadTo(390f, 757.35f, 390f, 770.18f)
                quadTo(390f, 783f, 381.38f, 791.5f)
                quadTo(372.75f, 800f, 360f, 800f)
                lineTo(180f, 800f)
                close()
                moveTo(450f, 850f)
                lineTo(450f, 110f)
                quadTo(450f, 97.25f, 458.68f, 88.62f)
                quadTo(467.35f, 80f, 480.18f, 80f)
                quadTo(493f, 80f, 501.5f, 88.62f)
                quadTo(510f, 97.25f, 510f, 110f)
                lineTo(510f, 160f)
                lineTo(780f, 160f)
                quadTo(804f, 160f, 822f, 178f)
                quadTo(840f, 196f, 840f, 220f)
                lineTo(840f, 740f)
                quadTo(840f, 764f, 822f, 782f)
                quadTo(804f, 800f, 780f, 800f)
                lineTo(510f, 800f)
                lineTo(510f, 850f)
                quadTo(510f, 862.75f, 501.32f, 871.37f)
                quadTo(492.65f, 880f, 479.82f, 880f)
                quadTo(467f, 880f, 458.5f, 871.37f)
                quadTo(450f, 862.75f, 450f, 850f)
                close()
                moveTo(510f, 740f)
                lineTo(780f, 740f)
                lineTo(780f, 220f)
                lineTo(510f, 220f)
                lineTo(510f, 740f)
                close()
                moveTo(180f, 740f)
                lineTo(180f, 220f)
                lineTo(180f, 740f)
                close()
                moveTo(780f, 740f)
                lineTo(780f, 220f)
                lineTo(780f, 740f)
                close()
            }
        }.build()
        return _SplitScene!!
    }

@Suppress("ObjectPropertyName")
private var _SplitScene: ImageVector? = null
