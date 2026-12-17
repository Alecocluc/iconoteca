package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.EditDocument: ImageVector
    get() {
        if (_EditDocument != null) {
            return _EditDocument!!
        }
        _EditDocument = ImageVector.Builder(
            name = "EditDocument",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(560f, 880f)
                lineTo(560f, 757f)
                lineTo(823f, 495f)
                lineTo(945f, 617f)
                lineTo(683f, 880f)
                lineTo(560f, 880f)
                close()
                moveTo(860f, 617f)
                lineTo(823f, 580f)
                lineTo(860f, 617f)
                close()
                moveTo(620f, 820f)
                lineTo(658f, 820f)
                lineTo(779f, 698f)
                lineTo(761f, 679f)
                lineTo(742f, 661f)
                lineTo(620f, 782f)
                lineTo(620f, 820f)
                close()
                moveTo(160f, 880f)
                lineTo(160f, 80f)
                lineTo(560f, 80f)
                lineTo(800f, 320f)
                lineTo(800f, 436f)
                lineTo(740f, 436f)
                lineTo(740f, 360f)
                lineTo(520f, 360f)
                lineTo(520f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(500f, 820f)
                lineTo(500f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(510f, 480f)
                close()
                moveTo(761f, 679f)
                lineTo(742f, 661f)
                lineTo(779f, 698f)
                lineTo(761f, 679f)
                close()
            }
        }.build()
        return _EditDocument!!
    }

@Suppress("ObjectPropertyName")
private var _EditDocument: ImageVector? = null
