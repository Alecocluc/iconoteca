package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LocationCity: ImageVector
    get() {
        if (_LocationCity != null) {
            return _LocationCity!!
        }
        _LocationCity = ImageVector.Builder(
            name = "LocationCity",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 282f)
                lineTo(367f, 282f)
                lineTo(367f, 190f)
                lineTo(480f, 80f)
                lineTo(593f, 190f)
                lineTo(593f, 448f)
                lineTo(840f, 448f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(286f, 780f)
                lineTo(286f, 674f)
                lineTo(180f, 674f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 614f)
                lineTo(286f, 614f)
                lineTo(286f, 508f)
                lineTo(180f, 508f)
                lineTo(180f, 614f)
                close()
                moveTo(180f, 448f)
                lineTo(286f, 448f)
                lineTo(286f, 342f)
                lineTo(180f, 342f)
                lineTo(180f, 448f)
                close()
                moveTo(427f, 780f)
                lineTo(533f, 780f)
                lineTo(533f, 674f)
                lineTo(427f, 674f)
                lineTo(427f, 780f)
                close()
                moveTo(427f, 614f)
                lineTo(533f, 614f)
                lineTo(533f, 508f)
                lineTo(427f, 508f)
                lineTo(427f, 614f)
                close()
                moveTo(427f, 448f)
                lineTo(533f, 448f)
                lineTo(533f, 342f)
                lineTo(427f, 342f)
                lineTo(427f, 448f)
                close()
                moveTo(427f, 282f)
                lineTo(533f, 282f)
                lineTo(533f, 176f)
                lineTo(427f, 176f)
                lineTo(427f, 282f)
                close()
                moveTo(674f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 674f)
                lineTo(674f, 674f)
                lineTo(674f, 780f)
                close()
                moveTo(674f, 614f)
                lineTo(780f, 614f)
                lineTo(780f, 508f)
                lineTo(674f, 508f)
                lineTo(674f, 614f)
                close()
            }
        }.build()
        return _LocationCity!!
    }

@Suppress("ObjectPropertyName")
private var _LocationCity: ImageVector? = null
