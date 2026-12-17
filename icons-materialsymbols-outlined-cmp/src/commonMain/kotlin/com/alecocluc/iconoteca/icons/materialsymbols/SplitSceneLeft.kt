package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SplitSceneLeft: ImageVector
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
                moveTo(570f, 800f)
                lineTo(570f, 740f)
                lineTo(780f, 740f)
                lineTo(780f, 220f)
                lineTo(570f, 220f)
                lineTo(570f, 160f)
                lineTo(780f, 160f)
                quadTo(804f, 160f, 822f, 178f)
                quadTo(840f, 196f, 840f, 220f)
                lineTo(840f, 740f)
                quadTo(840f, 764f, 822f, 782f)
                quadTo(804f, 800f, 780f, 800f)
                lineTo(570f, 800f)
                close()
                moveTo(450f, 880f)
                lineTo(450f, 800f)
                lineTo(180f, 800f)
                quadTo(156f, 800f, 138f, 782f)
                quadTo(120f, 764f, 120f, 740f)
                lineTo(120f, 220f)
                quadTo(120f, 196f, 138f, 178f)
                quadTo(156f, 160f, 180f, 160f)
                lineTo(450f, 160f)
                lineTo(450f, 80f)
                lineTo(510f, 80f)
                lineTo(510f, 880f)
                lineTo(450f, 880f)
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
