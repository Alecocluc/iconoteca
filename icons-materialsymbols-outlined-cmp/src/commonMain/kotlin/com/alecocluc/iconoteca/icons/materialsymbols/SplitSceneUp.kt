package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SplitSceneUp: ImageVector
    get() {
        if (_SplitSceneUp != null) {
            return _SplitSceneUp!!
        }
        _SplitSceneUp = ImageVector.Builder(
            name = "SplitSceneUp",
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
                lineTo(160f, 570f)
                lineTo(220f, 570f)
                lineTo(220f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 570f)
                lineTo(800f, 570f)
                lineTo(800f, 780f)
                quadTo(800f, 804f, 782f, 822f)
                quadTo(764f, 840f, 740f, 840f)
                lineTo(220f, 840f)
                close()
                moveTo(80f, 510f)
                lineTo(80f, 450f)
                lineTo(160f, 450f)
                lineTo(160f, 180f)
                quadTo(160f, 156f, 178f, 138f)
                quadTo(196f, 120f, 220f, 120f)
                lineTo(740f, 120f)
                quadTo(764f, 120f, 782f, 138f)
                quadTo(800f, 156f, 800f, 180f)
                lineTo(800f, 450f)
                lineTo(880f, 450f)
                lineTo(880f, 510f)
                lineTo(80f, 510f)
                close()
                moveTo(740f, 780f)
                lineTo(220f, 780f)
                lineTo(740f, 780f)
                close()
            }
        }.build()
        return _SplitSceneUp!!
    }

@Suppress("ObjectPropertyName")
private var _SplitSceneUp: ImageVector? = null
