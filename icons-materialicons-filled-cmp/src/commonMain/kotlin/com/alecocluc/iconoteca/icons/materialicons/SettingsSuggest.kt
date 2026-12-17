package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.SettingsSuggest: ImageVector
    get() {
        if (_SettingsSuggest != null) {
            return _SettingsSuggest!!
        }
        _SettingsSuggest = ImageVector.Builder(
            name = "SettingsSuggest",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.41f, 6.59f)
                lineTo(15f, 5.5f)
                lineToRelative(2.41f, -1.09f)
                lineTo(18.5f, 2f)
                lineToRelative(1.09f, 2.41f)
                lineTo(22f, 5.5f)
                lineToRelative(-2.41f, 1.09f)
                lineTo(18.5f, 9f)
                lineToRelative(-1.09f, -2.41f)
                close()
                moveToRelative(3.87f, 6.13f)
                lineTo(20.5f, 11f)
                lineToRelative(-0.78f, 1.72f)
                lineToRelative(-1.72f, 0.78f)
                lineToRelative(1.72f, 0.78f)
                lineToRelative(0.78f, 1.72f)
                lineToRelative(0.78f, -1.72f)
                lineTo(23f, 13.5f)
                lineToRelative(-1.72f, -0.78f)
                close()
                moveToRelative(-5.04f, 1.65f)
                lineToRelative(1.94f, 1.47f)
                lineToRelative(-2.5f, 4.33f)
                lineToRelative(-2.24f, -0.94f)
                curveToRelative(-0.2f, 0.13f, -0.42f, 0.26f, -0.64f, 0.37f)
                lineToRelative(-0.3f, 2.4f)
                horizontalLineToRelative(-5f)
                lineToRelative(-0.3f, -2.41f)
                curveToRelative(-0.22f, -0.11f, -0.43f, -0.23f, -0.64f, -0.37f)
                lineToRelative(-2.24f, 0.94f)
                lineToRelative(-2.5f, -4.33f)
                lineToRelative(1.94f, -1.47f)
                curveToRelative(-0.01f, -0.11f, -0.01f, -0.24f, -0.01f, -0.36f)
                reflectiveCurveToRelative(0f, -0.25f, 0.01f, -0.37f)
                lineToRelative(-1.94f, -1.47f)
                lineToRelative(2.5f, -4.33f)
                lineToRelative(2.24f, 0.94f)
                curveToRelative(0.2f, -0.13f, 0.42f, -0.26f, 0.64f, -0.37f)
                lineTo(7.5f, 6f)
                horizontalLineToRelative(5f)
                lineToRelative(0.3f, 2.41f)
                curveToRelative(0.22f, 0.11f, 0.43f, 0.23f, 0.64f, 0.37f)
                lineToRelative(2.24f, -0.94f)
                lineToRelative(2.5f, 4.33f)
                lineToRelative(-1.94f, 1.47f)
                curveToRelative(0.01f, 0.12f, 0.01f, 0.24f, 0.01f, 0.37f)
                reflectiveCurveToRelative(0f, 0.24f, -0.01f, 0.36f)
                close()
                moveTo(13f, 14f)
                curveToRelative(0f, -1.66f, -1.34f, -3f, -3f, -3f)
                reflectiveCurveToRelative(-3f, 1.34f, -3f, 3f)
                reflectiveCurveToRelative(1.34f, 3f, 3f, 3f)
                reflectiveCurveToRelative(3f, -1.34f, 3f, -3f)
                close()
            }
        }.build()
        return _SettingsSuggest!!
    }

@Suppress("ObjectPropertyName")
private var _SettingsSuggest: ImageVector? = null
