package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SettingsBackupRestore: ImageVector
    get() {
        if (_SettingsBackupRestore != null) {
            return _SettingsBackupRestore!!
        }
        _SettingsBackupRestore = ImageVector.Builder(
            name = "SettingsBackupRestore",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.77f, 3f)
                curveToRelative(-2.65f, 0.07f, -5f, 1.28f, -6.6f, 3.16f)
                lineTo(3.85f, 4.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.85f, 0.36f)
                verticalLineTo(9.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4.29f)
                curveToRelative(0.45f, 0f, 0.67f, -0.54f, 0.35f, -0.85f)
                lineTo(6.59f, 7.59f)
                curveTo(7.88f, 6.02f, 9.82f, 5f, 12f, 5f)
                curveToRelative(4.32f, 0f, 7.74f, 3.94f, 6.86f, 8.41f)
                curveToRelative(-0.54f, 2.77f, -2.81f, 4.98f, -5.58f, 5.47f)
                curveToRelative(-3.8f, 0.68f, -7.18f, -1.74f, -8.05f, -5.16f)
                curveToRelative(-0.12f, -0.42f, -0.52f, -0.72f, -0.96f, -0.72f)
                curveToRelative(-0.65f, 0f, -1.14f, 0.61f, -0.98f, 1.23f)
                curveTo(4.28f, 18.12f, 7.8f, 21f, 12f, 21f)
                curveToRelative(5.06f, 0f, 9.14f, -4.17f, 9f, -9.26f)
                curveToRelative(-0.14f, -4.88f, -4.35f, -8.86f, -9.23f, -8.74f)
                close()
                moveTo(14f, 12f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                close()
            }
        }.build()
        return _SettingsBackupRestore!!
    }

@Suppress("ObjectPropertyName")
private var _SettingsBackupRestore: ImageVector? = null
