package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SettingsInputAntenna: ImageVector
    get() {
        if (_SettingsInputAntenna != null) {
            return _SettingsInputAntenna!!
        }
        _SettingsInputAntenna = ImageVector.Builder(
            name = "SettingsInputAntenna",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 5f)
                curveToRelative(-3.48f, 0f, -6.37f, 2.54f, -6.91f, 5.87f)
                curveToRelative(-0.1f, 0.59f, 0.39f, 1.13f, 1f, 1.13f)
                curveToRelative(0.49f, 0f, 0.9f, -0.36f, 0.98f, -0.85f)
                curveTo(7.48f, 8.79f, 9.53f, 7f, 12f, 7f)
                reflectiveCurveToRelative(4.52f, 1.79f, 4.93f, 4.15f)
                curveToRelative(0.08f, 0.49f, 0.49f, 0.85f, 0.98f, 0.85f)
                curveToRelative(0.61f, 0f, 1.09f, -0.54f, 0.99f, -1.13f)
                arcTo(6.984f, 6.984f, 0f, false, false, 12f, 5f)
                close()
                moveToRelative(1f, 9.29f)
                arcToRelative(2.518f, 2.518f, 0f, false, false, 1.41f, -2.99f)
                curveToRelative(-0.22f, -0.81f, -0.87f, -1.47f, -1.68f, -1.7f)
                curveToRelative(-1.69f, -0.48f, -3.23f, 0.78f, -3.23f, 2.4f)
                curveToRelative(0f, 1.02f, 0.62f, 1.9f, 1.5f, 2.29f)
                verticalLineToRelative(3.3f)
                lineToRelative(-2.71f, 2.7f)
                arcTo(0.996f, 0.996f, 0f, true, false, 9.7f, 21.7f)
                lineToRelative(2.3f, -2.3f)
                lineToRelative(2.3f, 2.3f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(13f, 17.59f)
                verticalLineToRelative(-3.3f)
                close()
                moveTo(12f, 1f)
                curveTo(6.3f, 1f, 1.61f, 5.34f, 1.05f, 10.9f)
                curveToRelative(-0.05f, 0.59f, 0.41f, 1.1f, 1f, 1.1f)
                curveToRelative(0.51f, 0f, 0.94f, -0.38f, 0.99f, -0.88f)
                curveTo(3.48f, 6.56f, 7.33f, 3f, 12f, 3f)
                reflectiveCurveToRelative(8.52f, 3.56f, 8.96f, 8.12f)
                curveToRelative(0.05f, 0.5f, 0.48f, 0.88f, 0.99f, 0.88f)
                curveToRelative(0.59f, 0f, 1.06f, -0.51f, 1f, -1.1f)
                curveTo(22.39f, 5.34f, 17.7f, 1f, 12f, 1f)
                close()
            }
        }.build()
        return _SettingsInputAntenna!!
    }

@Suppress("ObjectPropertyName")
private var _SettingsInputAntenna: ImageVector? = null
