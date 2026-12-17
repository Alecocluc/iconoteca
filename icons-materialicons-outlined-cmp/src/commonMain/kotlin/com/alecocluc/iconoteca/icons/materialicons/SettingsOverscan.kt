package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SettingsOverscan: ImageVector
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
                moveTo(12.01f, 5.5f)
                lineTo(10f, 8f)
                horizontalLineToRelative(4f)
                lineToRelative(-1.99f, -2.5f)
                close()
                moveTo(18f, 10f)
                verticalLineToRelative(4f)
                lineToRelative(2.5f, -1.99f)
                lineTo(18f, 10f)
                close()
                moveTo(6f, 10f)
                lineToRelative(-2.5f, 2.01f)
                lineTo(6f, 14f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(8f, 6f)
                horizontalLineToRelative(-4f)
                lineToRelative(2.01f, 2.5f)
                lineTo(14f, 16f)
                close()
                moveToRelative(7f, -13f)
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
            }
        }.build()
        return _SettingsOverscan!!
    }

@Suppress("ObjectPropertyName")
private var _SettingsOverscan: ImageVector? = null
