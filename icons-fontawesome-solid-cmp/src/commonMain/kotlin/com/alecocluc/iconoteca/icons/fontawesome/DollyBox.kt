package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.DollyBox: ImageVector
    get() {
        if (_DollyBox != null) {
            return _DollyBox!!
        }
        _DollyBox = ImageVector.Builder(
            name = "DollyBox",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 0f)
                curveTo(14.3f, 0f, 0f, 14.3f, 0f, 32f)
                reflectiveCurveTo(14.3f, 64f, 32f, 64f)
                lineToRelative(72.9f, 0f)
                lineToRelative(92.1f, 276.2f)
                curveToRelative(-22.5f, 17.6f, -37f, 45f, -37f, 75.8f)
                curveToRelative(0f, 53f, 43f, 96f, 96f, 96f)
                curveToRelative(52.4f, 0f, 95.1f, -42f, 96f, -94.3f)
                lineToRelative(202.1f, -67.4f)
                curveToRelative(16.8f, -5.6f, 25.8f, -23.7f, 20.2f, -40.5f)
                reflectiveCurveToRelative(-23.7f, -25.8f, -40.5f, -20.2f)
                lineTo(331.8f, 357f)
                curveToRelative(-17.2f, -22.1f, -43.9f, -36.5f, -74f, -37f)
                lineTo(165.7f, 43.8f)
                curveTo(156.9f, 17.6f, 132.5f, 0f, 104.9f, 0f)
                lineTo(32f, 0f)
                close()
                moveTo(208f, 416f)
                arcToRelative(48f, 48f, 0f, true, true, 96f, 0f)
                arcToRelative(48f, 48f, 0f, true, true, -96f, 0f)
                close()
                moveTo(280.5f, 89.3f)
                curveToRelative(-25.2f, 8.2f, -39f, 35.3f, -30.8f, 60.5f)
                lineToRelative(39.6f, 121.7f)
                curveToRelative(8.2f, 25.2f, 35.3f, 39f, 60.5f, 30.8f)
                lineToRelative(121.7f, -39.6f)
                curveToRelative(25.2f, -8.2f, 39f, -35.3f, 30.8f, -60.5f)
                lineTo(462.8f, 80.5f)
                curveToRelative(-8.2f, -25.2f, -35.3f, -39f, -60.5f, -30.8f)
                lineTo(280.5f, 89.3f)
                close()
            }
        }.build()
        return _DollyBox!!
    }

@Suppress("ObjectPropertyName")
private var _DollyBox: ImageVector? = null
