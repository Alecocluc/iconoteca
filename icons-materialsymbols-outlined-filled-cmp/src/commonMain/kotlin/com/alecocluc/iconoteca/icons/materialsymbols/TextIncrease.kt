package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TextIncrease: ImageVector
    get() {
        if (_TextIncrease != null) {
            return _TextIncrease!!
        }
        _TextIncrease = ImageVector.Builder(
            name = "TextIncrease",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 760f)
                lineTo(260f, 200f)
                lineTo(340f, 200f)
                lineTo(560f, 760f)
                lineTo(485f, 760f)
                lineTo(428f, 610f)
                lineTo(172f, 610f)
                lineTo(115f, 760f)
                lineTo(40f, 760f)
                close()
                moveTo(196f, 546f)
                lineTo(404f, 546f)
                lineTo(302f, 275f)
                lineTo(298f, 275f)
                lineTo(196f, 546f)
                close()
                moveTo(730f, 640f)
                lineTo(730f, 510f)
                lineTo(600f, 510f)
                lineTo(600f, 450f)
                lineTo(730f, 450f)
                lineTo(730f, 320f)
                lineTo(790f, 320f)
                lineTo(790f, 450f)
                lineTo(920f, 450f)
                lineTo(920f, 510f)
                lineTo(790f, 510f)
                lineTo(790f, 640f)
                lineTo(730f, 640f)
                close()
            }
        }.build()
        return _TextIncrease!!
    }

@Suppress("ObjectPropertyName")
private var _TextIncrease: ImageVector? = null
