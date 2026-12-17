package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FlashOn: ImageVector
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
                moveTo(404.5f, 821.5f)
                quadTo(400f, 816f, 400f, 808f)
                lineTo(400f, 560f)
                lineTo(340f, 560f)
                quadTo(315f, 560f, 297.5f, 542.5f)
                quadTo(280f, 525f, 280f, 500f)
                lineTo(280f, 140f)
                quadTo(280f, 115f, 297.5f, 97.5f)
                quadTo(315f, 80f, 340f, 80f)
                lineTo(618f, 80f)
                quadTo(641f, 80f, 656f, 98.5f)
                quadTo(671f, 117f, 664f, 140f)
                lineTo(600f, 360f)
                lineTo(674f, 360f)
                quadTo(701f, 360f, 714f, 384f)
                quadTo(727f, 408f, 711f, 431f)
                lineTo(441f, 821f)
                quadTo(436f, 828f, 429.5f, 829.5f)
                quadTo(423f, 831f, 416f, 829f)
                quadTo(409f, 827f, 404.5f, 821.5f)
                close()
            }
        }.build()
        return _FlashOn!!
    }

@Suppress("ObjectPropertyName")
private var _FlashOn: ImageVector? = null
