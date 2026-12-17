package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FlexDirection: ImageVector
    get() {
        if (_FlexDirection != null) {
            return _FlexDirection!!
        }
        _FlexDirection = ImageVector.Builder(
            name = "FlexDirection",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 520f)
                lineTo(440f, 520f)
                lineTo(440f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(80f, 440f)
                lineTo(80f, 160f)
                lineTo(440f, 160f)
                lineTo(440f, 440f)
                lineTo(80f, 440f)
                close()
                moveTo(140f, 380f)
                lineTo(380f, 380f)
                lineTo(380f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 380f)
                close()
                moveTo(734f, 800f)
                lineTo(548f, 614f)
                lineTo(590f, 572f)
                lineTo(704f, 685f)
                lineTo(704f, 160f)
                lineTo(764f, 160f)
                lineTo(764f, 685f)
                lineTo(878f, 572f)
                lineTo(920f, 614f)
                lineTo(734f, 800f)
                close()
            }
        }.build()
        return _FlexDirection!!
    }

@Suppress("ObjectPropertyName")
private var _FlexDirection: ImageVector? = null
