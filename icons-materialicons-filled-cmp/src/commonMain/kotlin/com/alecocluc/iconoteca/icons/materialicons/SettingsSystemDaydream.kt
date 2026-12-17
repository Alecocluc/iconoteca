package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.SettingsSystemDaydream: ImageVector
    get() {
        if (_SettingsSystemDaydream != null) {
            return _SettingsSystemDaydream!!
        }
        _SettingsSystemDaydream = ImageVector.Builder(
            name = "SettingsSystemDaydream",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 16f)
                horizontalLineToRelative(6.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                horizontalLineToRelative(-0.05f)
                curveToRelative(-0.24f, -1.69f, -1.69f, -3f, -3.45f, -3f)
                curveToRelative(-1.4f, 0f, -2.6f, 0.83f, -3.16f, 2.02f)
                horizontalLineToRelative(-0.16f)
                arcTo(2.994f, 2.994f, 0f, false, false, 6f, 13f)
                curveToRelative(0f, 1.66f, 1.34f, 3f, 3f, 3f)
                close()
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
            }
        }.build()
        return _SettingsSystemDaydream!!
    }

@Suppress("ObjectPropertyName")
private var _SettingsSystemDaydream: ImageVector? = null
