package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Stumbleupon: ImageVector
    get() {
        if (_Stumbleupon != null) {
            return _Stumbleupon!!
        }
        _Stumbleupon = ImageVector.Builder(
            name = "Stumbleupon",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(502.9f, 266f)
                lineToRelative(0f, 69.7f)
                curveToRelative(0f, 62.1f, -50.3f, 112.4f, -112.4f, 112.4f)
                curveToRelative(-61.8f, 0f, -112.4f, -49.8f, -112.4f, -111.3f)
                lineToRelative(0f, -70.2f)
                lineToRelative(34.3f, 16f)
                lineToRelative(51.1f, -15.2f)
                lineToRelative(0f, 70.6f)
                curveToRelative(0f, 14.7f, 12f, 26.5f, 26.7f, 26.5f)
                reflectiveCurveTo(417f, 352.7f, 417f, 338f)
                lineToRelative(0f, -72f)
                lineToRelative(85.9f, 0f)
                close()
                moveTo(278.2f, 207.8f)
                lineToRelative(34.3f, 16f)
                lineToRelative(51.1f, -15.2f)
                lineToRelative(0f, -35.6f)
                curveToRelative(0f, -60.5f, -51.1f, -109f, -112.1f, -109f)
                curveToRelative(-60.8f, 0f, -112.1f, 48.2f, -112.1f, 108.2f)
                lineToRelative(0f, 162.4f)
                curveToRelative(0f, 14.9f, -12f, 26.7f, -26.7f, 26.7f)
                reflectiveCurveTo(86f, 349.5f, 86f, 334.6f)
                lineToRelative(0f, -68.6f)
                lineToRelative(-86f, 0f)
                lineToRelative(0f, 69.7f)
                curveToRelative(0f, 62f, 50.3f, 112.3f, 112.4f, 112.3f)
                curveToRelative(61.6f, 0f, 112.4f, -49.5f, 112.4f, -110.8f)
                lineToRelative(0f, -160.3f)
                curveToRelative(0f, -14.7f, 12f, -26.7f, 26.7f, -26.7f)
                reflectiveCurveToRelative(26.7f, 12f, 26.7f, 26.7f)
                lineToRelative(0f, 30.9f)
                close()
            }
        }.build()
        return _Stumbleupon!!
    }

@Suppress("ObjectPropertyName")
private var _Stumbleupon: ImageVector? = null
