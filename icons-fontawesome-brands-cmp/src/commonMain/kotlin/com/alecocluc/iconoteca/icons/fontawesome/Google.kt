package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Google: ImageVector
    get() {
        if (_Google != null) {
            return _Google!!
        }
        _Google = ImageVector.Builder(
            name = "Google",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(500f, 261.8f)
                curveTo(500f, 403.3f, 403.1f, 504f, 260f, 504f)
                curveTo(122.8f, 504f, 12f, 393.2f, 12f, 256f)
                reflectiveCurveTo(122.8f, 8f, 260f, 8f)
                curveToRelative(66.8f, 0f, 123f, 24.5f, 166.3f, 64.9f)
                lineToRelative(-67.5f, 64.9f)
                curveToRelative(-88.3f, -85.2f, -252.5f, -21.2f, -252.5f, 118.2f)
                curveToRelative(0f, 86.5f, 69.1f, 156.6f, 153.7f, 156.6f)
                curveToRelative(98.2f, 0f, 135f, -70.4f, 140.8f, -106.9f)
                lineToRelative(-140.8f, 0f)
                lineToRelative(0f, -85.3f)
                lineToRelative(236.1f, 0f)
                curveToRelative(2.3f, 12.7f, 3.9f, 24.9f, 3.9f, 41.4f)
                close()
            }
        }.build()
        return _Google!!
    }

@Suppress("ObjectPropertyName")
private var _Google: ImageVector? = null
