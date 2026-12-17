package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.VolumeDown: ImageVector
    get() {
        if (_VolumeDown != null) {
            return _VolumeDown!!
        }
        _VolumeDown = ImageVector.Builder(
            name = "VolumeDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 600f)
                lineTo(200f, 360f)
                lineTo(360f, 360f)
                lineTo(560f, 160f)
                lineTo(560f, 800f)
                lineTo(360f, 600f)
                lineTo(200f, 600f)
                close()
                moveTo(620f, 648f)
                lineTo(620f, 311f)
                quadTo(674f, 328f, 707f, 375f)
                quadTo(740f, 422f, 740f, 480f)
                quadTo(740f, 539f, 707f, 585f)
                quadTo(674f, 631f, 620f, 648f)
                close()
                moveTo(500f, 312f)
                lineTo(387f, 420f)
                lineTo(260f, 420f)
                lineTo(260f, 540f)
                lineTo(387f, 540f)
                lineTo(500f, 649f)
                lineTo(500f, 312f)
                close()
                moveTo(378f, 480f)
                close()
            }
        }.build()
        return _VolumeDown!!
    }

@Suppress("ObjectPropertyName")
private var _VolumeDown: ImageVector? = null
