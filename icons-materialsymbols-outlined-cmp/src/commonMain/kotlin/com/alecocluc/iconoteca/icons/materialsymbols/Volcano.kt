package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Volcano: ImageVector
    get() {
        if (_Volcano != null) {
            return _Volcano!!
        }
        _Volcano = ImageVector.Builder(
            name = "Volcano",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(240f, 520f)
                lineTo(360f, 520f)
                lineTo(440f, 320f)
                lineTo(720f, 320f)
                lineTo(880f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(172f, 820f)
                lineTo(800f, 820f)
                lineTo(675f, 380f)
                lineTo(480f, 380f)
                lineTo(400f, 580f)
                lineTo(279f, 580f)
                lineTo(172f, 820f)
                close()
                moveTo(543f, 180f)
                lineTo(543f, 40f)
                lineTo(603f, 40f)
                lineTo(603f, 180f)
                lineTo(543f, 180f)
                close()
                moveTo(724f, 256f)
                lineTo(682f, 214f)
                lineTo(781f, 115f)
                lineTo(824f, 157f)
                lineTo(724f, 256f)
                close()
                moveTo(422f, 256f)
                lineTo(323f, 157f)
                lineTo(365f, 114f)
                lineTo(464f, 214f)
                lineTo(422f, 256f)
                close()
                moveTo(800f, 820f)
                lineTo(172f, 820f)
                lineTo(800f, 820f)
                close()
            }
        }.build()
        return _Volcano!!
    }

@Suppress("ObjectPropertyName")
private var _Volcano: ImageVector? = null
