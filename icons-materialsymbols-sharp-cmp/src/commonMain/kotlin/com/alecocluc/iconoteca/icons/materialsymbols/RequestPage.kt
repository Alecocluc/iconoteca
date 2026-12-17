package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.RequestPage: ImageVector
    get() {
        if (_RequestPage != null) {
            return _RequestPage!!
        }
        _RequestPage = ImageVector.Builder(
            name = "RequestPage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 720f)
                lineTo(510f, 720f)
                lineTo(510f, 680f)
                lineTo(600f, 680f)
                lineTo(600f, 490f)
                lineTo(420f, 490f)
                lineTo(420f, 420f)
                lineTo(600f, 420f)
                lineTo(600f, 360f)
                lineTo(510f, 360f)
                lineTo(510f, 320f)
                lineTo(450f, 320f)
                lineTo(450f, 360f)
                lineTo(360f, 360f)
                lineTo(360f, 550f)
                lineTo(540f, 550f)
                lineTo(540f, 620f)
                lineTo(360f, 620f)
                lineTo(360f, 680f)
                lineTo(450f, 680f)
                lineTo(450f, 720f)
                close()
                moveTo(160f, 880f)
                lineTo(160f, 80f)
                lineTo(561f, 80f)
                lineTo(800f, 319f)
                lineTo(800f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 346f)
                lineTo(534f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                close()
                moveTo(220f, 820f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                close()
            }
        }.build()
        return _RequestPage!!
    }

@Suppress("ObjectPropertyName")
private var _RequestPage: ImageVector? = null
