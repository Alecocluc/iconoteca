package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CloseFullscreen: ImageVector
    get() {
        if (_CloseFullscreen != null) {
            return _CloseFullscreen!!
        }
        _CloseFullscreen = ImageVector.Builder(
            name = "CloseFullscreen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(122f, 880f)
                lineTo(80f, 838f)
                lineTo(378f, 540f)
                lineTo(160f, 540f)
                lineTo(160f, 480f)
                lineTo(480f, 480f)
                lineTo(480f, 800f)
                lineTo(420f, 800f)
                lineTo(420f, 582f)
                lineTo(122f, 880f)
                close()
                moveTo(480f, 480f)
                lineTo(480f, 160f)
                lineTo(540f, 160f)
                lineTo(540f, 378f)
                lineTo(838f, 80f)
                lineTo(880f, 122f)
                lineTo(582f, 420f)
                lineTo(800f, 420f)
                lineTo(800f, 480f)
                lineTo(480f, 480f)
                close()
            }
        }.build()
        return _CloseFullscreen!!
    }

@Suppress("ObjectPropertyName")
private var _CloseFullscreen: ImageVector? = null
