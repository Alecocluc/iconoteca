package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.AirplanemodeInactive: ImageVector
    get() {
        if (_AirplanemodeInactive != null) {
            return _AirplanemodeInactive!!
        }
        _AirplanemodeInactive = ImageVector.Builder(
            name = "AirplanemodeInactive",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 14.6f)
                curveToRelative(0f, 0.7f, -0.67f, 1.2f, -1.34f, 1.01f)
                lineToRelative(-3.15f, -0.93f)
                lineToRelative(-7.01f, -7.01f)
                verticalLineTo(3.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(9f)
                lineToRelative(7.98f, 4.7f)
                curveToRelative(0.32f, 0.18f, 0.52f, 0.53f, 0.52f, 0.9f)
                close()
                moveToRelative(-8.5f, -1.1f)
                lineTo(9.56f, 9.56f)
                lineTo(3.51f, 3.51f)
                arcTo(0.996f, 0.996f, 0f, true, false, 2.1f, 4.92f)
                lineToRelative(5.67f, 5.67f)
                lineToRelative(-5.25f, 3.11f)
                curveToRelative(-0.32f, 0.18f, -0.52f, 0.53f, -0.52f, 0.9f)
                curveToRelative(0f, 0.7f, 0.67f, 1.2f, 1.34f, 1.01f)
                lineToRelative(7.16f, -2.1f)
                verticalLineTo(19f)
                lineToRelative(-2.26f, 1.35f)
                curveToRelative(-0.15f, 0.09f, -0.24f, 0.26f, -0.24f, 0.43f)
                verticalLineToRelative(0.58f)
                curveToRelative(0f, 0.33f, 0.31f, 0.57f, 0.62f, 0.49f)
                lineToRelative(2.92f, -0.73f)
                lineTo(12f, 21f)
                lineToRelative(0.38f, 0.09f)
                lineToRelative(0.42f, 0.11f)
                lineToRelative(1.9f, 0.48f)
                lineToRelative(0.67f, 0.17f)
                curveToRelative(0.32f, 0.08f, 0.62f, -0.16f, 0.62f, -0.49f)
                verticalLineToRelative(-0.58f)
                curveToRelative(0f, -0.18f, -0.09f, -0.34f, -0.24f, -0.43f)
                lineTo(13.5f, 19f)
                verticalLineToRelative(-2.67f)
                lineToRelative(5.57f, 5.57f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(13.5f, 13.5f)
                close()
            }
        }.build()
        return _AirplanemodeInactive!!
    }

@Suppress("ObjectPropertyName")
private var _AirplanemodeInactive: ImageVector? = null
