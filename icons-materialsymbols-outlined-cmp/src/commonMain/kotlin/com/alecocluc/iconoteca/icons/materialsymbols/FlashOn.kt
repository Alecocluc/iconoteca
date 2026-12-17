package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FlashOn: ImageVector
    get() {
        if (_FlashOn != null) {
            return _FlashOn!!
        }
        _FlashOn = ImageVector.Builder(
            name = "FlashOn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(460f, 688f)
                lineTo(646f, 420f)
                lineTo(520f, 420f)
                lineTo(601f, 140f)
                lineTo(340f, 140f)
                lineTo(340f, 500f)
                lineTo(460f, 500f)
                lineTo(460f, 688f)
                close()
                moveTo(400f, 880f)
                lineTo(400f, 560f)
                lineTo(280f, 560f)
                lineTo(280f, 80f)
                lineTo(680f, 80f)
                lineTo(600f, 360f)
                lineTo(760f, 360f)
                lineTo(400f, 880f)
                close()
                moveTo(460f, 500f)
                lineTo(340f, 500f)
                lineTo(460f, 500f)
                close()
            }
        }.build()
        return _FlashOn!!
    }

@Suppress("ObjectPropertyName")
private var _FlashOn: ImageVector? = null
