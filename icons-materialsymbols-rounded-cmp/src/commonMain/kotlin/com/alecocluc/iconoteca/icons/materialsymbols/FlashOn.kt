package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.FlashOn: ImageVector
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
                moveTo(711f, 431f)
                lineTo(441f, 821f)
                quadTo(436f, 828f, 429.5f, 829.5f)
                quadTo(423f, 831f, 416.1f, 828.84f)
                quadTo(409.2f, 826.69f, 404.6f, 821.3f)
                quadTo(400f, 815.91f, 400f, 808f)
                lineTo(400f, 560f)
                lineTo(340f, 560f)
                quadTo(315.25f, 560f, 297.63f, 542.37f)
                quadTo(280f, 524.75f, 280f, 500f)
                lineTo(280f, 140f)
                quadTo(280f, 115.25f, 297.63f, 97.62f)
                quadTo(315.25f, 80f, 340f, 80f)
                lineTo(618f, 80f)
                quadTo(641f, 80f, 656f, 98.5f)
                quadTo(671f, 117f, 664f, 140f)
                lineTo(600f, 360f)
                lineTo(674f, 360f)
                quadTo(700.87f, 360f, 713.94f, 384f)
                quadTo(727f, 408f, 711f, 431f)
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
