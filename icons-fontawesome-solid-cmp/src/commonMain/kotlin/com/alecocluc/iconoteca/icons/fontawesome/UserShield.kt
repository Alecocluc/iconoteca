package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.UserShield: ImageVector
    get() {
        if (_UserShield != null) {
            return _UserShield!!
        }
        _UserShield = ImageVector.Builder(
            name = "UserShield",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 248f)
                arcToRelative(120f, 120f, 0f, true, false, 0f, -240f)
                arcToRelative(120f, 120f, 0f, true, false, 0f, 240f)
                close()
                moveToRelative(-29.7f, 56f)
                curveTo(95.8f, 304f, 16f, 383.8f, 16f, 482.3f)
                curveTo(16f, 498.7f, 29.3f, 512f, 45.7f, 512f)
                lineToRelative(251.5f, 0f)
                curveTo(261f, 469.4f, 240f, 414.5f, 240f, 356.4f)
                lineToRelative(0f, -31.1f)
                curveToRelative(0f, -7.3f, 1f, -14.5f, 2.9f, -21.3f)
                lineToRelative(-48.6f, 0f)
                close()
                moveToRelative(251f, 184.5f)
                lineToRelative(-13.3f, 6.3f)
                lineToRelative(0f, -188.1f)
                lineToRelative(96f, 32f)
                lineToRelative(0f, 19.6f)
                curveToRelative(0f, 55.8f, -32.2f, 106.5f, -82.7f, 130.3f)
                close()
                moveTo(421.9f, 259.5f)
                lineToRelative(-112f, 37.3f)
                curveToRelative(-13.1f, 4.4f, -21.9f, 16.6f, -21.9f, 30.4f)
                lineToRelative(0f, 31.1f)
                curveToRelative(0f, 74.4f, 43f, 142.1f, 110.2f, 173.7f)
                lineToRelative(18.5f, 8.7f)
                curveToRelative(4.8f, 2.2f, 10f, 3.4f, 15.2f, 3.4f)
                reflectiveCurveToRelative(10.5f, -1.2f, 15.2f, -3.4f)
                lineToRelative(18.5f, -8.7f)
                curveTo(533f, 500.3f, 576f, 432.6f, 576f, 358.2f)
                lineToRelative(0f, -31.1f)
                curveToRelative(0f, -13.8f, -8.8f, -26f, -21.9f, -30.4f)
                lineToRelative(-112f, -37.3f)
                curveToRelative(-6.6f, -2.2f, -13.7f, -2.2f, -20.2f, 0f)
                close()
            }
        }.build()
        return _UserShield!!
    }

@Suppress("ObjectPropertyName")
private var _UserShield: ImageVector? = null
