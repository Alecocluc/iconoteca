package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Children: ImageVector
    get() {
        if (_Children != null) {
            return _Children!!
        }
        _Children = ImageVector.Builder(
            name = "Children",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160.5f, 0f)
                arcToRelative(64f, 64f, 0f, true, true, 0f, 128f)
                arcToRelative(64f, 64f, 0f, true, true, 0f, -128f)
                close()
                moveToRelative(-72f, 480f)
                lineToRelative(0f, -80f)
                lineToRelative(-17.8f, 0f)
                curveToRelative(-10.9f, 0f, -18.6f, -10.7f, -15.2f, -21.1f)
                lineTo(86.7f, 285.5f)
                lineTo(58f, 323.3f)
                curveToRelative(-10.7f, 14.1f, -30.8f, 16.8f, -44.8f, 6.2f)
                reflectiveCurveTo(-3.7f, 298.7f, 7f, 284.7f)
                lineTo(65.9f, 207f)
                curveToRelative(22.4f, -29.6f, 57.5f, -47f, 94.6f, -47f)
                reflectiveCurveToRelative(72.2f, 17.4f, 94.6f, 47f)
                lineTo(314f, 284.7f)
                curveToRelative(10.7f, 14.1f, 7.9f, 34.2f, -6.2f, 44.8f)
                reflectiveCurveToRelative(-34.2f, 7.9f, -44.8f, -6.2f)
                lineToRelative(-28.7f, -37.8f)
                lineToRelative(31.1f, 93.4f)
                curveToRelative(3.5f, 10.4f, -4.3f, 21.1f, -15.2f, 21.1f)
                lineToRelative(-17.8f, 0f)
                lineToRelative(0f, 80f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -80f)
                lineToRelative(-16f, 0f)
                lineToRelative(0f, 80f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                close()
                moveTo(480.5f, 0f)
                arcToRelative(64f, 64f, 0f, true, true, 0f, 128f)
                arcToRelative(64f, 64f, 0f, true, true, 0f, -128f)
                close()
                moveToRelative(-8f, 384f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -179.5f)
                lineToRelative(-12.9f, 20.5f)
                curveToRelative(-9.4f, 15f, -29.2f, 19.4f, -44.1f, 10f)
                reflectiveCurveToRelative(-19.4f, -29.2f, -10f, -44.1f)
                lineToRelative(51.7f, -82.1f)
                curveToRelative(17.6f, -27.9f, 48.3f, -44.9f, 81.2f, -44.9f)
                lineToRelative(12.3f, 0f)
                curveToRelative(33f, 0f, 63.7f, 16.9f, 81.2f, 44.9f)
                lineTo(619.6f, 287f)
                curveToRelative(9.4f, 15f, 4.9f, 34.7f, -10f, 44.1f)
                reflectiveCurveToRelative(-34.7f, 4.9f, -44.1f, -10f)
                lineToRelative(-12.9f, -20.5f)
                lineToRelative(0f, 179.5f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -96f)
                lineToRelative(-16f, 0f)
                close()
            }
        }.build()
        return _Children!!
    }

@Suppress("ObjectPropertyName")
private var _Children: ImageVector? = null
