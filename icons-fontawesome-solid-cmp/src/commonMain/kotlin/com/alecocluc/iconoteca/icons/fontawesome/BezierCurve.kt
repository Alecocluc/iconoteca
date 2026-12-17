package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BezierCurve: ImageVector
    get() {
        if (_BezierCurve != null) {
            return _BezierCurve!!
        }
        _BezierCurve = ImageVector.Builder(
            name = "BezierCurve",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(296f, 136f)
                lineToRelative(0f, -48f)
                lineToRelative(48f, 0f)
                lineToRelative(0f, 48f)
                lineToRelative(-48f, 0f)
                close()
                moveTo(288f, 32f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 4f)
                lineToRelative(-118.4f, 0f)
                curveTo(111.2f, 62.7f, 89.3f, 48f, 64f, 48f)
                curveTo(28.7f, 48f, 0f, 76.7f, 0f, 112f)
                reflectiveCurveToRelative(28.7f, 64f, 64f, 64f)
                curveToRelative(25.3f, 0f, 47.2f, -14.7f, 57.6f, -36f)
                lineToRelative(66.9f, 0f)
                curveToRelative(-58.9f, 39.6f, -98.9f, 105f, -104f, 180f)
                lineTo(80f, 320f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(64f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineToRelative(-3.3f, 0f)
                curveToRelative(5.9f, -67f, 48.5f, -123.4f, 107.5f, -149.1f)
                curveToRelative(8.6f, 12.7f, 23.2f, 21.1f, 39.8f, 21.1f)
                lineToRelative(64f, 0f)
                curveToRelative(16.6f, 0f, 31.1f, -8.4f, 39.8f, -21.1f)
                curveToRelative(59f, 25.7f, 101.6f, 82.1f, 107.5f, 149.1f)
                lineToRelative(-3.3f, 0f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(64f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineToRelative(-4.5f, 0f)
                curveToRelative(-5f, -75f, -45.1f, -140.4f, -104f, -180f)
                lineToRelative(66.9f, 0f)
                curveToRelative(10.4f, 21.3f, 32.3f, 36f, 57.6f, 36f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                reflectiveCurveToRelative(-28.7f, -64f, -64f, -64f)
                curveToRelative(-25.3f, 0f, -47.2f, 14.7f, -57.6f, 36f)
                lineToRelative(-118.4f, 0f)
                lineToRelative(0f, -4f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineToRelative(-64f, 0f)
                close()
                moveTo(88f, 376f)
                lineToRelative(48f, 0f)
                lineToRelative(0f, 48f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, -48f)
                close()
                moveToRelative(416f, 48f)
                lineToRelative(0f, -48f)
                lineToRelative(48f, 0f)
                lineToRelative(0f, 48f)
                lineToRelative(-48f, 0f)
                close()
            }
        }.build()
        return _BezierCurve!!
    }

@Suppress("ObjectPropertyName")
private var _BezierCurve: ImageVector? = null
