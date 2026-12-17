package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.DriversLicense: ImageVector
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
                moveTo(0f, 96f)
                curveTo(0f, 60.7f, 28.7f, 32f, 64f, 32f)
                lineToRelative(448f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineTo(0f, 96f)
                close()
                moveToRelative(0f, 48f)
                lineToRelative(576f, 0f)
                lineToRelative(0f, 272f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 480f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 144f)
                close()
                moveTo(247.3f, 416f)
                curveToRelative(20.2f, 0f, 35.3f, -19.4f, 22.4f, -35f)
                curveToRelative(-14.7f, -17.7f, -36.9f, -29f, -61.7f, -29f)
                lineToRelative(-64f, 0f)
                curveToRelative(-24.8f, 0f, -47f, 11.3f, -61.7f, 29f)
                curveToRelative(-12.9f, 15.6f, 2.2f, 35f, 22.4f, 35f)
                lineToRelative(142.5f, 0f)
                close()
                moveTo(176f, 312f)
                arcToRelative(56f, 56f, 0f, true, false, 0f, -112f)
                arcToRelative(56f, 56f, 0f, true, false, 0f, 112f)
                close()
                moveTo(360f, 208f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(112f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-112f, 0f)
                close()
                moveToRelative(0f, 96f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(112f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-112f, 0f)
                close()
            }
        }.build()
        return _DriversLicense!!
    }

@Suppress("ObjectPropertyName")
private var _DriversLicense: ImageVector? = null
