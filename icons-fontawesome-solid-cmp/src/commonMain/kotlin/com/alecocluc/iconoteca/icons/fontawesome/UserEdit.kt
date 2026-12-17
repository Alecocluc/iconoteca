package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.UserEdit: ImageVector
    get() {
        if (_UserEdit != null) {
            return _UserEdit!!
        }
        _UserEdit = ImageVector.Builder(
            name = "UserEdit",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256.1f, 248f)
                arcToRelative(120f, 120f, 0f, true, false, 0f, -240f)
                arcToRelative(120f, 120f, 0f, true, false, 0f, 240f)
                close()
                moveToRelative(-29.7f, 56f)
                curveToRelative(-98.5f, 0f, -178.3f, 79.8f, -178.3f, 178.3f)
                curveToRelative(0f, 16.4f, 13.3f, 29.7f, 29.7f, 29.7f)
                lineToRelative(196.5f, 0f)
                lineToRelative(10.9f, -54.5f)
                curveToRelative(4.3f, -21.7f, 15f, -41.6f, 30.6f, -57.2f)
                lineToRelative(67.3f, -67.3f)
                curveToRelative(-28f, -18.3f, -61.4f, -28.9f, -97.4f, -28.9f)
                lineToRelative(-59.4f, 0f)
                close()
                moveTo(332.3f, 466.9f)
                lineToRelative(-11.9f, 59.6f)
                curveToRelative(-0.2f, 0.9f, -0.3f, 1.9f, -0.3f, 2.9f)
                curveToRelative(0f, 8f, 6.5f, 14.6f, 14.6f, 14.6f)
                curveToRelative(1f, 0f, 1.9f, -0.1f, 2.9f, -0.3f)
                lineToRelative(59.6f, -11.9f)
                curveToRelative(12.4f, -2.5f, 23.8f, -8.6f, 32.7f, -17.5f)
                lineToRelative(118.9f, -118.9f)
                lineToRelative(-80f, -80f)
                lineToRelative(-118.9f, 118.9f)
                curveToRelative(-8.9f, 8.9f, -15f, 20.3f, -17.5f, 32.7f)
                close()
                moveToRelative(267.8f, -123f)
                curveToRelative(22.1f, -22.1f, 22.1f, -57.9f, 0f, -80f)
                reflectiveCurveToRelative(-57.9f, -22.1f, -80f, 0f)
                lineToRelative(-28.8f, 28.8f)
                lineToRelative(80f, 80f)
                lineToRelative(28.8f, -28.8f)
                close()
            }
        }.build()
        return _UserEdit!!
    }

@Suppress("ObjectPropertyName")
private var _UserEdit: ImageVector? = null
