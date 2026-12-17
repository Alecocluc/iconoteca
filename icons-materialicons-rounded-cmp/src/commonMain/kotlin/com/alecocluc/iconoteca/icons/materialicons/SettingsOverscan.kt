package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SettingsOverscan: ImageVector
    get() {
        if (_SettingsOverscan != null) {
            return _SettingsOverscan!!
        }
        _SettingsOverscan = ImageVector.Builder(
            name = "SettingsOverscan",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.01f, 7f)
                lineTo(10f, 9f)
                horizontalLineToRelative(4f)
                lineToRelative(-1.99f, -2f)
                close()
                moveTo(17f, 10f)
                verticalLineToRelative(4f)
                lineToRelative(2f, -1.99f)
                lineTo(17f, 10f)
                close()
                moveTo(7f, 10f)
                lineToRelative(-2f, 2.01f)
                lineTo(7f, 14f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(7f, 5f)
                horizontalLineToRelative(-4f)
                lineToRelative(2.01f, 2f)
                lineTo(14f, 15f)
                close()
                moveToRelative(6f, -11f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(0f, 14.01f)
                horizontalLineTo(4f)
                verticalLineTo(5.99f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(12.02f)
                close()
            }
        }.build()
        return _SettingsOverscan!!
    }

@Suppress("ObjectPropertyName")
private var _SettingsOverscan: ImageVector? = null
