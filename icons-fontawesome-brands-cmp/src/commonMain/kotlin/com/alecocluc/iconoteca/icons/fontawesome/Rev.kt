package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Rev: ImageVector
    get() {
        if (_Rev != null) {
            return _Rev!!
        }
        _Rev = ImageVector.Builder(
            name = "Rev",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(158.7f, 274.9f)
                arcToRelative(65.6f, 65.6f, 0f, true, true, 131.2f, 0f)
                arcToRelative(65.6f, 65.6f, 0f, true, true, -131.2f, 0f)
                close()
                moveToRelative(270.7f, -5.1f)
                lineToRelative(-0.1f, 0f)
                curveToRelative(-0.7f, -29.3f, -7.7f, -58.2f, -20.5f, -84.6f)
                reflectiveCurveToRelative(-31.2f, -49.7f, -53.8f, -68.4f)
                lineTo(309.6f, 143f)
                curveToRelative(22f, 14.2f, 40.1f, 33.8f, 52.7f, 56.8f)
                reflectiveCurveToRelative(19.1f, 48.8f, 19.1f, 75.1f)
                curveToRelative(0f, 86.6f, -70.5f, 157.1f, -157.1f, 157.1f)
                reflectiveCurveTo(67.2f, 361.5f, 67.2f, 274.9f)
                curveToRelative(0f, -81.9f, 63f, -149.3f, 143f, -156.4f)
                lineToRelative(0f, 39.1f)
                lineToRelative(108.8f, -62.8f)
                lineToRelative(-108.8f, -62.8f)
                lineToRelative(0f, 38.3f)
                curveToRelative(-106.7f, 7.2f, -191f, 96f, -191f, 204.6f)
                curveToRelative(0f, 111.6f, 89.1f, 202.3f, 200.1f, 205f)
                lineToRelative(0f, 0.1f)
                lineToRelative(210.2f, 0f)
                lineToRelative(0f, -210.2f)
                close()
            }
        }.build()
        return _Rev!!
    }

@Suppress("ObjectPropertyName")
private var _Rev: ImageVector? = null
