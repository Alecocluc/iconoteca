package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.UserXmark: ImageVector
    get() {
        if (_UserXmark != null) {
            return _UserXmark!!
        }
        _UserXmark = ImageVector.Builder(
            name = "UserXmark",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(254.1f, 304f)
                curveToRelative(98.5f, 0f, 178.3f, 79.8f, 178.3f, 178.3f)
                curveToRelative(0f, 16.4f, -13.3f, 29.7f, -29.7f, 29.7f)
                lineTo(46.1f, 512f)
                curveToRelative(-16.4f, 0f, -29.7f, -13.3f, -29.7f, -29.7f)
                curveToRelative(0f, -98.5f, 79.8f, -178.3f, 178.3f, -178.3f)
                lineToRelative(59.4f, 0f)
                close()
                moveTo(530.3f, 108.1f)
                curveToRelative(9.4f, -9.4f, 24.6f, -9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, 24.6f, 0f, 33.9f)
                lineToRelative(-33.9f, 33.9f)
                lineToRelative(33.9f, 33.9f)
                curveToRelative(9.4f, 9.4f, 9.4f, 24.6f, 0f, 33.9f)
                reflectiveCurveToRelative(-24.6f, 9.4f, -33.9f, 0f)
                lineToRelative(-33.9f, -33.9f)
                lineToRelative(-33.9f, 33.9f)
                curveToRelative(-9.4f, 9.4f, -24.6f, 9.4f, -33.9f, 0f)
                reflectiveCurveToRelative(-9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(33.9f, -33.9f)
                lineToRelative(-33.9f, -33.9f)
                curveToRelative(-9.4f, -9.4f, -9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(24.6f, -9.4f, 33.9f, 0f)
                lineToRelative(33.9f, 33.9f)
                lineToRelative(33.9f, -33.9f)
                close()
                moveTo(224.4f, 248f)
                arcToRelative(120f, 120f, 0f, true, true, 0f, -240f)
                arcToRelative(120f, 120f, 0f, true, true, 0f, 240f)
                close()
            }
        }.build()
        return _UserXmark!!
    }

@Suppress("ObjectPropertyName")
private var _UserXmark: ImageVector? = null
