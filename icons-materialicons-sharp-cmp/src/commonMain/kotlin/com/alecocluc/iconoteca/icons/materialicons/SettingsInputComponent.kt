package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.SettingsInputComponent: ImageVector
    get() {
        if (_SettingsInputComponent != null) {
            return _SettingsInputComponent!!
        }
        _SettingsInputComponent = ImageVector.Builder(
            name = "SettingsInputComponent",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 2f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(4f)
                horizontalLineTo(1f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                verticalLineTo(6f)
                horizontalLineTo(5f)
                verticalLineTo(2f)
                close()
                moveToRelative(4f, 16.82f)
                horizontalLineToRelative(2f)
                verticalLineTo(23f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-4.18f)
                horizontalLineToRelative(2f)
                verticalLineTo(14f)
                horizontalLineTo(9f)
                verticalLineToRelative(4.82f)
                close()
                moveToRelative(-8f, 0f)
                horizontalLineToRelative(2f)
                verticalLineTo(23f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-4.18f)
                horizontalLineToRelative(2f)
                verticalLineTo(14f)
                horizontalLineTo(1f)
                verticalLineToRelative(4.82f)
                close()
                moveTo(21f, 6f)
                verticalLineTo(2f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                verticalLineTo(6f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(-8f, -4f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(4f)
                horizontalLineTo(9f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                verticalLineTo(6f)
                horizontalLineToRelative(-2f)
                verticalLineTo(2f)
                close()
                moveToRelative(4f, 16.82f)
                horizontalLineToRelative(2f)
                verticalLineTo(23f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-4.18f)
                horizontalLineToRelative(2f)
                verticalLineTo(14f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(4.82f)
                close()
            }
        }.build()
        return _SettingsInputComponent!!
    }

@Suppress("ObjectPropertyName")
private var _SettingsInputComponent: ImageVector? = null
