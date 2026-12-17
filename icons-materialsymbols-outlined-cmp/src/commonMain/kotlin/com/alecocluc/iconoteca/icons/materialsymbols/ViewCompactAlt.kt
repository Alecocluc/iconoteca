package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ViewCompactAlt: ImageVector
    get() {
        if (_ViewCompactAlt != null) {
            return _ViewCompactAlt!!
        }
        _ViewCompactAlt = ImageVector.Builder(
            name = "ViewCompactAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(325f, 635f)
                lineTo(465f, 635f)
                lineTo(465f, 495f)
                lineTo(325f, 495f)
                lineTo(325f, 635f)
                close()
                moveTo(325f, 465f)
                lineTo(465f, 465f)
                lineTo(465f, 325f)
                lineTo(325f, 325f)
                lineTo(325f, 465f)
                close()
                moveTo(495f, 635f)
                lineTo(635f, 635f)
                lineTo(635f, 495f)
                lineTo(495f, 495f)
                lineTo(495f, 635f)
                close()
                moveTo(495f, 465f)
                lineTo(635f, 465f)
                lineTo(635f, 325f)
                lineTo(495f, 325f)
                lineTo(495f, 465f)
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
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _ViewCompactAlt!!
    }

@Suppress("ObjectPropertyName")
private var _ViewCompactAlt: ImageVector? = null
