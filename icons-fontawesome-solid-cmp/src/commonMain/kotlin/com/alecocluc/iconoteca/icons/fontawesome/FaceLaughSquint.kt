package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FaceLaughSquint: ImageVector
    get() {
        if (_FaceLaughSquint != null) {
            return _FaceLaughSquint!!
        }
        _FaceLaughSquint = ImageVector.Builder(
            name = "FaceLaughSquint",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, -512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, 512f)
                close()
                moveTo(107.7f, 332.1f)
                curveTo(102f, 318f, 113.4f, 304f, 128.6f, 304f)
                lineToRelative(254.9f, 0f)
                curveToRelative(15.2f, 0f, 26.6f, 14f, 20.9f, 28.1f)
                curveToRelative(-23.8f, 58.6f, -81.2f, 99.9f, -148.3f, 99.9f)
                reflectiveCurveToRelative(-124.6f, -41.3f, -148.3f, -99.9f)
                close()
                moveToRelative(15f, -188.8f)
                curveToRelative(4.5f, -6.8f, 13.3f, -9.2f, 20.6f, -5.5f)
                lineToRelative(79.6f, 40f)
                curveToRelative(5.4f, 2.7f, 8.8f, 8.2f, 8.8f, 14.3f)
                reflectiveCurveToRelative(-3.4f, 11.6f, -8.8f, 14.3f)
                lineToRelative(-79.6f, 40f)
                curveToRelative(-7.3f, 3.6f, -16.1f, 1.3f, -20.6f, -5.5f)
                reflectiveCurveToRelative(-3.1f, -15.9f, 3.1f, -21.1f)
                lineTo(159f, 192f)
                lineTo(125.8f, 164.3f)
                curveToRelative(-6.2f, -5.2f, -7.6f, -14.3f, -3.1f, -21.1f)
                close()
                moveToRelative(263.6f, 21.1f)
                lineTo(353f, 192f)
                lineTo(386.2f, 219.7f)
                curveToRelative(6.2f, 5.2f, 7.6f, 14.3f, 3.1f, 21.1f)
                reflectiveCurveToRelative(-13.3f, 9.2f, -20.6f, 5.5f)
                lineToRelative(-79.6f, -40f)
                curveToRelative(-5.4f, -2.7f, -8.8f, -8.2f, -8.8f, -14.3f)
                reflectiveCurveToRelative(3.4f, -11.6f, 8.8f, -14.3f)
                lineToRelative(79.6f, -40f)
                curveToRelative(7.3f, -3.6f, 16.1f, -1.3f, 20.6f, 5.5f)
                reflectiveCurveToRelative(3.1f, 15.9f, -3.1f, 21.1f)
                close()
            }
        }.build()
        return _FaceLaughSquint!!
    }

@Suppress("ObjectPropertyName")
private var _FaceLaughSquint: ImageVector? = null
