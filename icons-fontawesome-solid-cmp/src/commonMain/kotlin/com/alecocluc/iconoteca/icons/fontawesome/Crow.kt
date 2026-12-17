package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Crow: ImageVector
    get() {
        if (_Crow != null) {
            return _Crow!!
        }
        _Crow = ImageVector.Builder(
            name = "Crow",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(456.5f, 0f)
                curveToRelative(-48.6f, 0f, -88f, 39.4f, -88f, 88f)
                lineToRelative(0f, 36f)
                lineToRelative(-355.2f, 266.4f)
                curveTo(-0.8f, 401f, -3.7f, 421f, 6.9f, 435.2f)
                reflectiveCurveToRelative(30.6f, 17f, 44.8f, 6.4f)
                lineToRelative(76.8f, -57.6f)
                lineToRelative(131.3f, 0f)
                lineToRelative(46.6f, 113.1f)
                lineToRelative(1f, 2.2f)
                curveToRelative(5.7f, 10.7f, 18.8f, 15.5f, 30.3f, 10.8f)
                reflectiveCurveToRelative(17.3f, -17.3f, 13.9f, -29f)
                lineToRelative(-0.8f, -2.3f)
                lineToRelative(-39.1f, -94.9f)
                lineToRelative(40.9f, 0f)
                curveToRelative(1.1f, 0f, 2.2f, 0f, 3.2f, 0f)
                lineToRelative(46.6f, 113.2f)
                lineToRelative(1f, 2.2f)
                curveToRelative(5.7f, 10.7f, 18.8f, 15.5f, 30.3f, 10.8f)
                reflectiveCurveToRelative(17.3f, -17.3f, 13.9f, -29f)
                lineToRelative(-0.8f, -2.3f)
                lineToRelative(-42f, -102f)
                curveTo(485.3f, 354.1f, 544.5f, 280f, 544.5f, 192f)
                lineToRelative(0f, -72f)
                lineToRelative(80.5f, -20.1f)
                curveToRelative(8.6f, -2.1f, 13.8f, -10.8f, 11.6f, -19.4f)
                curveToRelative(-7.1f, -28.5f, -32.7f, -48.5f, -62.1f, -48.5f)
                lineToRelative(-50.1f, 0f)
                curveTo(508.2f, 12.5f, 483.8f, 0f, 456.5f, 0f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, 48f)
                arcToRelative(24f, 24f, 0f, true, true, 0f, -48f)
                close()
            }
        }.build()
        return _Crow!!
    }

@Suppress("ObjectPropertyName")
private var _Crow: ImageVector? = null
