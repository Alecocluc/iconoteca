package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SplitSceneRight: ImageVector
    get() {
        if (_SplitSceneRight != null) {
            return _SplitSceneRight!!
        }
        _SplitSceneRight = ImageVector.Builder(
            name = "SplitSceneRight",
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
                quadTo(373f, 160f, 381.5f, 168.5f)
                quadTo(390f, 177f, 390f, 190f)
                lineTo(390f, 770f)
                quadTo(390f, 783f, 381.5f, 791.5f)
                quadTo(373f, 800f, 360f, 800f)
                lineTo(180f, 800f)
                close()
                moveTo(450f, 850f)
                lineTo(450f, 110f)
                quadTo(450f, 97f, 458.5f, 88.5f)
                quadTo(467f, 80f, 480f, 80f)
                quadTo(493f, 80f, 501.5f, 88.5f)
                quadTo(510f, 97f, 510f, 110f)
                lineTo(510f, 160f)
                lineTo(780f, 160f)
                quadTo(804f, 160f, 822f, 178f)
                quadTo(840f, 196f, 840f, 220f)
                lineTo(840f, 740f)
                quadTo(840f, 764f, 822f, 782f)
                quadTo(804f, 800f, 780f, 800f)
                lineTo(510f, 800f)
                lineTo(510f, 850f)
                quadTo(510f, 863f, 501.5f, 871.5f)
                quadTo(493f, 880f, 480f, 880f)
                quadTo(467f, 880f, 458.5f, 871.5f)
                quadTo(450f, 863f, 450f, 850f)
                close()
            }
        }.build()
        return _SplitSceneRight!!
    }

@Suppress("ObjectPropertyName")
private var _SplitSceneRight: ImageVector? = null
