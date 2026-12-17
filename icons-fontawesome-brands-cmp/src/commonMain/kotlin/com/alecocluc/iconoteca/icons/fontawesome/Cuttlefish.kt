package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Cuttlefish: ImageVector
    get() {
        if (_Cuttlefish != null) {
            return _Cuttlefish!!
        }
        _Cuttlefish = ImageVector.Builder(
            name = "Cuttlefish",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(348f, 305.5f)
                curveToRelative(-17.5f, 31.6f, -57.4f, 54.5f, -96f, 54.5f)
                curveToRelative(-56.6f, 0f, -104f, -47.4f, -104f, -104f)
                reflectiveCurveToRelative(47.4f, -104f, 104f, -104f)
                curveToRelative(38.6f, 0f, 78.5f, 22.9f, 96f, 54.5f)
                curveToRelative(13.7f, -50.9f, 41.7f, -93.3f, 87f, -117.8f)
                curveToRelative(-45.3f, -49.6f, -110.5f, -80.7f, -183f, -80.7f)
                curveToRelative(-137f, 0f, -248f, 111f, -248f, 248f)
                reflectiveCurveTo(115f, 504f, 252f, 504f)
                curveToRelative(72.5f, 0f, 137.7f, -31.1f, 183f, -80.7f)
                curveToRelative(-45.3f, -24.5f, -73.3f, -66.9f, -87f, -117.8f)
                close()
            }
        }.build()
        return _Cuttlefish!!
    }

@Suppress("ObjectPropertyName")
private var _Cuttlefish: ImageVector? = null
