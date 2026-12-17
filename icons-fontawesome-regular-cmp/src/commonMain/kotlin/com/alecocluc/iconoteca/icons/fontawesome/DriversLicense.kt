package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.DriversLicense: ImageVector
    get() {
        if (_DriversLicense != null) {
            return _DriversLicense!!
        }
        _DriversLicense = ImageVector.Builder(
            name = "DriversLicense",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(48f, 416f)
                lineToRelative(0f, -256f)
                lineToRelative(480f, 0f)
                lineToRelative(0f, 256f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineToRelative(-192f, 0f)
                curveToRelative(0f, -44.2f, -35.8f, -80f, -80f, -80f)
                lineToRelative(-64f, 0f)
                curveToRelative(-44.2f, 0f, -80f, 35.8f, -80f, 80f)
                lineToRelative(-32f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                close()
                moveTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(448f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -320f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 32f)
                close()
                moveTo(208f, 312f)
                arcToRelative(56f, 56f, 0f, true, false, 0f, -112f)
                arcToRelative(56f, 56f, 0f, true, false, 0f, 112f)
                close()
                moveTo(376f, 208f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(80f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-80f, 0f)
                close()
                moveToRelative(0f, 96f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(80f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-80f, 0f)
                close()
            }
        }.build()
        return _DriversLicense!!
    }

@Suppress("ObjectPropertyName")
private var _DriversLicense: ImageVector? = null
