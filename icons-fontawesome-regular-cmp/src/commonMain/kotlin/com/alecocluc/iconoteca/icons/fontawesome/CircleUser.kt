package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.CircleUser: ImageVector
    get() {
        if (_CircleUser != null) {
            return _CircleUser!!
        }
        _CircleUser = ImageVector.Builder(
            name = "CircleUser",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(406.5f, 399.6f)
                curveTo(387.4f, 352.9f, 341.5f, 320f, 288f, 320f)
                lineToRelative(-64f, 0f)
                curveToRelative(-53.5f, 0f, -99.4f, 32.9f, -118.5f, 79.6f)
                curveToRelative(-35.6f, -37.3f, -57.5f, -87.9f, -57.5f, -143.6f)
                curveToRelative(0f, -114.9f, 93.1f, -208f, 208f, -208f)
                reflectiveCurveToRelative(208f, 93.1f, 208f, 208f)
                curveToRelative(0f, 55.7f, -21.9f, 106.2f, -57.5f, 143.6f)
                close()
                moveToRelative(-40.1f, 32.7f)
                curveTo(334.4f, 452.4f, 296.6f, 464f, 256f, 464f)
                reflectiveCurveToRelative(-78.4f, -11.6f, -110.5f, -31.7f)
                curveToRelative(7.3f, -36.7f, 39.7f, -64.3f, 78.5f, -64.3f)
                lineToRelative(64f, 0f)
                curveToRelative(38.8f, 0f, 71.2f, 27.6f, 78.5f, 64.3f)
                close()
                moveTo(256f, 512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, -512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, 512f)
                close()
                moveToRelative(0f, -272f)
                arcToRelative(40f, 40f, 0f, true, true, 0f, -80f)
                arcToRelative(40f, 40f, 0f, true, true, 0f, 80f)
                close()
                moveToRelative(-88f, -40f)
                arcToRelative(88f, 88f, 0f, true, false, 176f, 0f)
                arcToRelative(88f, 88f, 0f, true, false, -176f, 0f)
                close()
            }
        }.build()
        return _CircleUser!!
    }

@Suppress("ObjectPropertyName")
private var _CircleUser: ImageVector? = null
