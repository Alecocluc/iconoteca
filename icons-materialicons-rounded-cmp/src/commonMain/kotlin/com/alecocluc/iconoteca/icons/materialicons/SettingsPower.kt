package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SettingsPower: ImageVector
    get() {
        if (_SettingsPower != null) {
            return _SettingsPower!!
        }
        _SettingsPower = ImageVector.Builder(
            name = "SettingsPower",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 24f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                close()
                moveToRelative(4f, 0f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                close()
                moveToRelative(0f, -22f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineTo(3f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                close()
                moveToRelative(3.94f, 3.06f)
                lineToRelative(-0.02f, 0.02f)
                curveToRelative(-0.41f, 0.41f, -0.36f, 1.08f, 0.08f, 1.46f)
                curveToRelative(1.51f, 1.34f, 2.33f, 3.43f, 1.88f, 5.7f)
                curveToRelative(-0.46f, 2.28f, -2.29f, 4.14f, -4.56f, 4.62f)
                arcTo(6.01f, 6.01f, 0f, false, true, 6f, 11f)
                curveToRelative(0f, -1.78f, 0.78f, -3.37f, 2.01f, -4.47f)
                curveToRelative(0.43f, -0.39f, 0.47f, -1.04f, 0.07f, -1.45f)
                lineToRelative(-0.02f, -0.02f)
                arcToRelative(0.991f, 0.991f, 0f, false, false, -1.36f, -0.04f)
                curveToRelative(-2.01f, 1.77f, -3.12f, 4.53f, -2.56f, 7.52f)
                curveToRelative(0.59f, 3.15f, 3.11f, 5.7f, 6.26f, 6.31f)
                curveToRelative(5.12f, 0.99f, 9.6f, -2.9f, 9.6f, -7.85f)
                curveToRelative(0f, -2.38f, -1.05f, -4.52f, -2.71f, -5.99f)
                arcToRelative(0.99f, 0.99f, 0f, false, false, -1.35f, 0.05f)
                close()
                moveTo(16f, 24f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                close()
            }
        }.build()
        return _SettingsPower!!
    }

@Suppress("ObjectPropertyName")
private var _SettingsPower: ImageVector? = null
