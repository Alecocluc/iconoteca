package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Insomnia: ImageVector
    get() {
        if (_Insomnia != null) {
            return _Insomnia!!
        }
        _Insomnia = ImageVector.Builder(
            name = "Insomnia",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.1356f, 3.4577f)
                curveToRelative(4.7179f, 0f, 8.5424f, 3.8245f, 8.5424f, 8.5424f)
                curveToRelative(0f, 4.7178f, -3.8245f, 8.5423f, -8.5424f, 8.5423f)
                curveToRelative(-4.7178f, 0f, -8.5423f, -3.8245f, -8.5423f, -8.5423f)
                curveToRelative(0f, -1.153f, 0.2284f, -2.2527f, 0.6425f, -3.2562f)
                curveToRelative(0.6046f, 0.8233f, 1.5796f, 1.3579f, 2.6795f, 1.3579f)
                curveToRelative(1.8347f, 0f, 3.322f, -1.4874f, 3.322f, -3.3221f)
                curveToRelative(0f, -1.0999f, -0.5345f, -2.0749f, -1.3579f, -2.6795f)
                curveToRelative(1.0036f, -0.414f, 2.1032f, -0.6425f, 3.2562f, -0.6425f)
                close()
                moveTo(12f, 0f)
                curveTo(5.3726f, 0f, 0f, 5.3726f, 0f, 12f)
                reflectiveCurveToRelative(5.3726f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.3726f, 12f, -12f)
                reflectiveCurveTo(18.6274f, 0f, 12f, 0f)
                close()
                moveToRelative(0f, 1.2203f)
                curveToRelative(5.9534f, 0f, 10.7797f, 4.8263f, 10.7797f, 10.7797f)
                reflectiveCurveTo(17.9534f, 22.7797f, 12f, 22.7797f)
                reflectiveCurveTo(1.2203f, 17.9534f, 1.2203f, 12f)
                reflectiveCurveTo(6.0466f, 1.2203f, 12f, 1.2203f)
                close()
            }
        }.build()
        return _Insomnia!!
    }

@Suppress("ObjectPropertyName")
private var _Insomnia: ImageVector? = null
