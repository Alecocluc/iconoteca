package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SplitScene2: ImageVector
    get() {
        if (_SplitScene2 != null) {
            return _SplitScene2!!
        }
        _SplitScene2 = ImageVector.Builder(
            name = "SplitScene2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 840f)
                quadTo(196f, 840f, 178f, 822f)
                quadTo(160f, 804f, 160f, 780f)
                lineTo(160f, 600f)
                quadTo(160f, 587.25f, 168.68f, 578.62f)
                quadTo(177.35f, 570f, 190.18f, 570f)
                quadTo(203f, 570f, 211.5f, 578.62f)
                quadTo(220f, 587.25f, 220f, 600f)
                lineTo(220f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 600f)
                quadTo(740f, 587.25f, 748.68f, 578.62f)
                quadTo(757.35f, 570f, 770.18f, 570f)
                quadTo(783f, 570f, 791.5f, 578.62f)
                quadTo(800f, 587.25f, 800f, 600f)
                lineTo(800f, 780f)
                quadTo(800f, 804f, 782f, 822f)
                quadTo(764f, 840f, 740f, 840f)
                lineTo(220f, 840f)
                close()
                moveTo(110f, 510f)
                quadTo(97.25f, 510f, 88.63f, 501.32f)
                quadTo(80f, 492.65f, 80f, 479.82f)
                quadTo(80f, 467f, 88.63f, 458.5f)
                quadTo(97.25f, 450f, 110f, 450f)
                lineTo(160f, 450f)
                lineTo(160f, 180f)
                quadTo(160f, 156f, 178f, 138f)
                quadTo(196f, 120f, 220f, 120f)
                lineTo(740f, 120f)
                quadTo(764f, 120f, 782f, 138f)
                quadTo(800f, 156f, 800f, 180f)
                lineTo(800f, 450f)
                lineTo(850f, 450f)
                quadTo(862.75f, 450f, 871.38f, 458.68f)
                quadTo(880f, 467.35f, 880f, 480.18f)
                quadTo(880f, 493f, 871.38f, 501.5f)
                quadTo(862.75f, 510f, 850f, 510f)
                lineTo(110f, 510f)
                close()
                moveTo(220f, 450f)
                lineTo(740f, 450f)
                lineTo(740f, 180f)
                lineTo(220f, 180f)
                lineTo(220f, 450f)
                close()
                moveTo(740f, 780f)
                lineTo(220f, 780f)
                lineTo(740f, 780f)
                close()
                moveTo(740f, 180f)
                lineTo(220f, 180f)
                lineTo(740f, 180f)
                close()
            }
        }.build()
        return _SplitScene2!!
    }

@Suppress("ObjectPropertyName")
private var _SplitScene2: ImageVector? = null
