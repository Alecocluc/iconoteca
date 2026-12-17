package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Sourcetree: ImageVector
    get() {
        if (_Sourcetree != null) {
            return _Sourcetree!!
        }
        _Sourcetree = ImageVector.Builder(
            name = "Sourcetree",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(427.4f, 203f)
                curveToRelative(0f, -112.1f, -90.9f, -203f, -203f, -203f)
                curveToRelative(-112.1f, -0.2f, -203f, 90.6f, -203.2f, 202.6f)
                curveToRelative(-0.1f, 43f, 13.5f, 84.8f, 38.7f, 119.6f)
                reflectiveCurveToRelative(60.9f, 60.6f, 101.8f, 73.8f)
                lineToRelative(0f, 101.7f)
                curveToRelative(0f, 3.8f, 1.5f, 7.4f, 4.2f, 10.1f)
                reflectiveCurveToRelative(6.3f, 4.2f, 10.1f, 4.2f)
                lineToRelative(96.4f, 0f)
                curveToRelative(3.8f, 0f, 7.4f, -1.5f, 10.1f, -4.2f)
                reflectiveCurveToRelative(4.2f, -6.3f, 4.2f, -10.1f)
                lineToRelative(0f, -101.6f)
                curveToRelative(40.8f, -13.2f, 76.5f, -39f, 101.7f, -73.7f)
                reflectiveCurveToRelative(38.9f, -76.5f, 39f, -119.4f)
                close()
                moveToRelative(-271.6f, 0f)
                curveToRelative(0f, -90.8f, 137.3f, -90.8f, 137.3f, 0f)
                curveToRelative(-0.1f, 89.9f, -137.3f, 91f, -137.3f, 0f)
                close()
            }
        }.build()
        return _Sourcetree!!
    }

@Suppress("ObjectPropertyName")
private var _Sourcetree: ImageVector? = null
