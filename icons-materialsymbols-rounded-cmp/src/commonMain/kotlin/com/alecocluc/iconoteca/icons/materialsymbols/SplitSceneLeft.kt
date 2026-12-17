package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SplitSceneLeft: ImageVector
    get() {
        if (_SplitSceneLeft != null) {
            return _SplitSceneLeft!!
        }
        _SplitSceneLeft = ImageVector.Builder(
            name = "SplitSceneLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(600f, 800f)
                quadTo(587.25f, 800f, 578.63f, 791.32f)
                quadTo(570f, 782.65f, 570f, 769.82f)
                quadTo(570f, 757f, 578.63f, 748.5f)
                quadTo(587.25f, 740f, 600f, 740f)
                lineTo(780f, 740f)
                lineTo(780f, 220f)
                lineTo(600f, 220f)
                quadTo(587.25f, 220f, 578.63f, 211.32f)
                quadTo(570f, 202.65f, 570f, 189.82f)
                quadTo(570f, 177f, 578.63f, 168.5f)
                quadTo(587.25f, 160f, 600f, 160f)
                lineTo(780f, 160f)
                quadTo(804f, 160f, 822f, 178f)
                quadTo(840f, 196f, 840f, 220f)
                lineTo(840f, 740f)
                quadTo(840f, 764f, 822f, 782f)
                quadTo(804f, 800f, 780f, 800f)
                lineTo(600f, 800f)
                close()
                moveTo(458.5f, 871.37f)
                quadTo(450f, 862.75f, 450f, 850f)
                lineTo(450f, 800f)
                lineTo(180f, 800f)
                quadTo(156f, 800f, 138f, 782f)
                quadTo(120f, 764f, 120f, 740f)
                lineTo(120f, 220f)
                quadTo(120f, 196f, 138f, 178f)
                quadTo(156f, 160f, 180f, 160f)
                lineTo(450f, 160f)
                lineTo(450f, 110f)
                quadTo(450f, 97.25f, 458.68f, 88.62f)
                quadTo(467.35f, 80f, 480.18f, 80f)
                quadTo(493f, 80f, 501.5f, 88.62f)
                quadTo(510f, 97.25f, 510f, 110f)
                lineTo(510f, 850f)
                quadTo(510f, 862.75f, 501.32f, 871.37f)
                quadTo(492.65f, 880f, 479.82f, 880f)
                quadTo(467f, 880f, 458.5f, 871.37f)
                close()
                moveTo(780f, 220f)
                lineTo(780f, 740f)
                lineTo(780f, 220f)
                close()
            }
        }.build()
        return _SplitSceneLeft!!
    }

@Suppress("ObjectPropertyName")
private var _SplitSceneLeft: ImageVector? = null
