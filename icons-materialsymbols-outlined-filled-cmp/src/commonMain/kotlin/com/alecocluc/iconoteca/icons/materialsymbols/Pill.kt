package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Pill: ImageVector
    get() {
        if (_Pill != null) {
            return _Pill!!
        }
        _Pill = ImageVector.Builder(
            name = "Pill",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(661f, 618f)
                lineTo(774f, 504f)
                quadTo(806f, 472f, 823f, 431f)
                quadTo(840f, 390f, 840f, 345f)
                quadTo(840f, 251f, 774.5f, 185.5f)
                quadTo(709f, 120f, 615f, 120f)
                quadTo(570f, 120f, 529f, 137f)
                quadTo(488f, 154f, 456f, 186f)
                lineTo(342f, 299f)
                lineTo(661f, 618f)
                close()
                moveTo(345f, 840f)
                quadTo(390f, 840f, 431f, 823f)
                quadTo(472f, 806f, 504f, 774f)
                lineTo(618f, 661f)
                lineTo(299f, 342f)
                lineTo(186f, 456f)
                quadTo(154f, 488f, 137f, 529f)
                quadTo(120f, 570f, 120f, 615f)
                quadTo(120f, 709f, 185.5f, 774.5f)
                quadTo(251f, 840f, 345f, 840f)
                close()
            }
        }.build()
        return _Pill!!
    }

@Suppress("ObjectPropertyName")
private var _Pill: ImageVector? = null
