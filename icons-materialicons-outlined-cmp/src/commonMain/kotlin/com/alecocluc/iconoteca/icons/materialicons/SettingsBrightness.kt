package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SettingsBrightness: ImageVector
    get() {
        if (_SettingsBrightness != null) {
            return _SettingsBrightness!!
        }
        _SettingsBrightness = ImageVector.Builder(
            name = "SettingsBrightness",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 3f)
                horizontalLineTo(3f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(18f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 16.01f)
                horizontalLineTo(3f)
                verticalLineTo(4.99f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(14.02f)
                close()
                moveTo(8f, 16f)
                horizontalLineToRelative(2.5f)
                lineToRelative(1.5f, 1.5f)
                lineToRelative(1.5f, -1.5f)
                horizontalLineTo(16f)
                verticalLineToRelative(-2.5f)
                lineToRelative(1.5f, -1.5f)
                lineToRelative(-1.5f, -1.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(-2.5f)
                lineTo(12f, 6.5f)
                lineTo(10.5f, 8f)
                horizontalLineTo(8f)
                verticalLineToRelative(2.5f)
                lineTo(6.5f, 12f)
                lineTo(8f, 13.5f)
                verticalLineTo(16f)
                close()
                moveToRelative(4f, -7f)
                curveToRelative(1.66f, 0f, 3f, 1.34f, 3f, 3f)
                reflectiveCurveToRelative(-1.34f, 3f, -3f, 3f)
                verticalLineTo(9f)
                close()
            }
        }.build()
        return _SettingsBrightness!!
    }

@Suppress("ObjectPropertyName")
private var _SettingsBrightness: ImageVector? = null
