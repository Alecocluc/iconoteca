package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SendTimeExtension: ImageVector
    get() {
        if (_SendTimeExtension != null) {
            return _SendTimeExtension!!
        }
        _SendTimeExtension = ImageVector.Builder(
            name = "SendTimeExtension",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 6f)
                verticalLineToRelative(6.26f)
                lineToRelative(2f, 1f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-4f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -5f, 0f)
                horizontalLineTo(5.01f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(3.8f)
                curveTo(5.7f, 9.8f, 6f, 11.96f, 6f, 12.5f)
                reflectiveCurveToRelative(-0.29f, 2.7f, -3f, 2.7f)
                verticalLineTo(19f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(3.8f)
                curveToRelative(0f, -2.16f, 1.37f, -2.78f, 2.2f, -2.94f)
                verticalLineToRelative(-2.03f)
                curveToRelative(-1.43f, 0.17f, -3.15f, 1.04f, -3.87f, 2.97f)
                horizontalLineTo(5f)
                verticalLineToRelative(-2.13f)
                curveToRelative(2.17f, -0.8f, 3f, -2.87f, 3f, -4.37f)
                curveToRelative(0f, -1.49f, -0.83f, -3.56f, -2.99f, -4.37f)
                verticalLineTo(6f)
                horizontalLineTo(11f)
                verticalLineTo(4f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                reflectiveCurveToRelative(0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 12f)
                verticalLineToRelative(4f)
                lineToRelative(4f, 1f)
                lineToRelative(-4f, 1f)
                verticalLineToRelative(4f)
                lineToRelative(10f, -5f)
                close()
            }
        }.build()
        return _SendTimeExtension!!
    }

@Suppress("ObjectPropertyName")
private var _SendTimeExtension: ImageVector? = null
