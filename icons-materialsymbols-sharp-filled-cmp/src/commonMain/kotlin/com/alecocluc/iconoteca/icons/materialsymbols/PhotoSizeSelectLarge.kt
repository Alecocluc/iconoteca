package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.PhotoSizeSelectLarge: ImageVector
    get() {
        if (_PhotoSizeSelectLarge != null) {
            return _PhotoSizeSelectLarge!!
        }
        _PhotoSizeSelectLarge = ImageVector.Builder(
            name = "PhotoSizeSelectLarge",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 268f)
                lineTo(692f, 268f)
                lineTo(692f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(217f, 737f)
                lineTo(600f, 737f)
                lineTo(469f, 564f)
                lineTo(369.33f, 701f)
                lineTo(308f, 615f)
                lineTo(217f, 737f)
                close()
                moveTo(780f, 692f)
                lineTo(780f, 609f)
                lineTo(840f, 609f)
                lineTo(840f, 692f)
                lineTo(780f, 692f)
                close()
                moveTo(780f, 521f)
                lineTo(780f, 438f)
                lineTo(840f, 438f)
                lineTo(840f, 521f)
                lineTo(780f, 521f)
                close()
                moveTo(780f, 351f)
                lineTo(780f, 268f)
                lineTo(840f, 268f)
                lineTo(840f, 351f)
                lineTo(780f, 351f)
                close()
                moveTo(268f, 180f)
                lineTo(268f, 120f)
                lineTo(351f, 120f)
                lineTo(351f, 180f)
                lineTo(268f, 180f)
                close()
                moveTo(439f, 180f)
                lineTo(439f, 120f)
                lineTo(522f, 120f)
                lineTo(522f, 180f)
                lineTo(439f, 180f)
                close()
                moveTo(609f, 180f)
                lineTo(609f, 120f)
                lineTo(692f, 120f)
                lineTo(692f, 180f)
                lineTo(609f, 180f)
                close()
                moveTo(120f, 180f)
                lineTo(120f, 120f)
                lineTo(180f, 120f)
                lineTo(180f, 180f)
                lineTo(120f, 180f)
                close()
                moveTo(840f, 180f)
                lineTo(780f, 180f)
                lineTo(780f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 180f)
                close()
                moveTo(780f, 840f)
                lineTo(780f, 780f)
                lineTo(840f, 780f)
                lineTo(840f, 840f)
                lineTo(780f, 840f)
                close()
            }
        }.build()
        return _PhotoSizeSelectLarge!!
    }

@Suppress("ObjectPropertyName")
private var _PhotoSizeSelectLarge: ImageVector? = null
