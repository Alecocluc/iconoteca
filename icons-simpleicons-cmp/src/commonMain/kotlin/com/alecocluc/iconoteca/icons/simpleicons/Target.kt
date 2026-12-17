package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Target: ImageVector
    get() {
        if (_Target != null) {
            return _Target!!
        }
        _Target = ImageVector.Builder(
            name = "Target",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.0005f, 0f)
                curveTo(18.627f, 0f, 24f, 5.373f, 24f, 12.0005f)
                curveTo(24f, 18.627f, 18.627f, 24f, 11.9995f, 24f)
                curveTo(5.373f, 24f, 0f, 18.627f, 0f, 11.9995f)
                curveTo(0f, 5.373f, 5.373f, 0f, 12.0005f, 0f)
                close()
                moveToRelative(0f, 19.826f)
                arcToRelative(7.8265f, 7.8265f, 0f, true, false, -0.001f, -15.652f)
                curveTo(7.7133f, 4.2246f, 4.2653f, 7.7136f, 4.2653f, 12f)
                curveToRelative(0f, 4.2864f, 3.448f, 7.7754f, 7.7342f, 7.826f)
                horizontalLineToRelative(0.001f)
                close()
                moveToRelative(0f, -3.9853f)
                arcToRelative(3.8402f, 3.8402f, 0f, true, true, 0f, -7.6803f)
                curveToRelative(2.1204f, 0.0006f, 3.839f, 1.7197f, 3.839f, 3.8401f)
                reflectiveCurveToRelative(-1.7186f, 3.8396f, -3.839f, 3.8402f)
                close()
            }
        }.build()
        return _Target!!
    }

@Suppress("ObjectPropertyName")
private var _Target: ImageVector? = null
