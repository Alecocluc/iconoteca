package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SplitSceneDown: ImageVector
    get() {
        if (_SplitSceneDown != null) {
            return _SplitSceneDown!!
        }
        _SplitSceneDown = ImageVector.Builder(
            name = "SplitSceneDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(190f, 390f)
                quadTo(177f, 390f, 168.5f, 381.5f)
                quadTo(160f, 373f, 160f, 360f)
                lineTo(160f, 180f)
                quadTo(160f, 156f, 178f, 138f)
                quadTo(196f, 120f, 220f, 120f)
                lineTo(740f, 120f)
                quadTo(764f, 120f, 782f, 138f)
                quadTo(800f, 156f, 800f, 180f)
                lineTo(800f, 360f)
                quadTo(800f, 373f, 791.5f, 381.5f)
                quadTo(783f, 390f, 770f, 390f)
                lineTo(190f, 390f)
                close()
                moveTo(220f, 840f)
                quadTo(196f, 840f, 178f, 822f)
                quadTo(160f, 804f, 160f, 780f)
                lineTo(160f, 510f)
                lineTo(110f, 510f)
                quadTo(97f, 510f, 88.5f, 501.5f)
                quadTo(80f, 493f, 80f, 480f)
                quadTo(80f, 467f, 88.5f, 458.5f)
                quadTo(97f, 450f, 110f, 450f)
                lineTo(850f, 450f)
                quadTo(863f, 450f, 871.5f, 458.5f)
                quadTo(880f, 467f, 880f, 480f)
                quadTo(880f, 493f, 871.5f, 501.5f)
                quadTo(863f, 510f, 850f, 510f)
                lineTo(800f, 510f)
                lineTo(800f, 780f)
                quadTo(800f, 804f, 782f, 822f)
                quadTo(764f, 840f, 740f, 840f)
                lineTo(220f, 840f)
                close()
            }
        }.build()
        return _SplitSceneDown!!
    }

@Suppress("ObjectPropertyName")
private var _SplitSceneDown: ImageVector? = null
