package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FlexWrap: ImageVector
    get() {
        if (_FlexWrap != null) {
            return _FlexWrap!!
        }
        _FlexWrap = ImageVector.Builder(
            name = "FlexWrap",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 880f)
                lineTo(40f, 520f)
                lineTo(280f, 520f)
                lineTo(280f, 880f)
                lineTo(40f, 880f)
                close()
                moveTo(360f, 880f)
                lineTo(360f, 520f)
                lineTo(600f, 520f)
                lineTo(600f, 880f)
                lineTo(360f, 880f)
                close()
                moveTo(680f, 880f)
                lineTo(680f, 520f)
                lineTo(920f, 520f)
                lineTo(920f, 880f)
                lineTo(680f, 880f)
                close()
                moveTo(420f, 820f)
                lineTo(540f, 820f)
                lineTo(540f, 580f)
                lineTo(420f, 580f)
                lineTo(420f, 820f)
                close()
                moveTo(40f, 440f)
                lineTo(40f, 80f)
                lineTo(280f, 80f)
                lineTo(280f, 440f)
                lineTo(40f, 440f)
                close()
                moveTo(360f, 440f)
                lineTo(360f, 80f)
                lineTo(600f, 80f)
                lineTo(600f, 440f)
                lineTo(360f, 440f)
                close()
                moveTo(680f, 440f)
                lineTo(680f, 80f)
                lineTo(920f, 80f)
                lineTo(920f, 440f)
                lineTo(680f, 440f)
                close()
                moveTo(100f, 380f)
                lineTo(220f, 380f)
                lineTo(220f, 140f)
                lineTo(100f, 140f)
                lineTo(100f, 380f)
                close()
                moveTo(740f, 380f)
                lineTo(860f, 380f)
                lineTo(860f, 140f)
                lineTo(740f, 140f)
                lineTo(740f, 380f)
                close()
            }
        }.build()
        return _FlexWrap!!
    }

@Suppress("ObjectPropertyName")
private var _FlexWrap: ImageVector? = null
