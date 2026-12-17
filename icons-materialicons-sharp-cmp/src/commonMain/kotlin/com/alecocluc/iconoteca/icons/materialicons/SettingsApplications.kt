package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.SettingsApplications: ImageVector
    get() {
        if (_SettingsApplications != null) {
            return _SettingsApplications!!
        }
        _SettingsApplications = ImageVector.Builder(
            name = "SettingsApplications",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 3f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(14f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
                moveToRelative(-1.75f, 9f)
                curveToRelative(0f, 0.24f, -0.02f, 0.47f, -0.05f, 0.71f)
                lineToRelative(0.01f, -0.02f)
                lineToRelative(1.47f, 1.16f)
                curveToRelative(0.14f, 0.1f, 0.23f, 0.18f, 0.23f, 0.18f)
                lineToRelative(-1.7f, 2.94f)
                lineToRelative(-2.02f, -0.8f)
                lineToRelative(0.02f, -0.03f)
                curveToRelative(-0.37f, 0.29f, -0.77f, 0.53f, -1.21f, 0.71f)
                horizontalLineToRelative(0.01f)
                lineToRelative(-0.27f, 1.85f)
                curveToRelative(-0.02f, 0.17f, -0.04f, 0.3f, -0.04f, 0.3f)
                horizontalLineToRelative(-3.4f)
                lineToRelative(-0.31f, -2.15f)
                horizontalLineTo(10f)
                arcToRelative(5.06f, 5.06f, 0f, false, true, -1.21f, -0.71f)
                lineToRelative(0.02f, 0.03f)
                lineToRelative(-2.02f, 0.8f)
                lineToRelative(-1.7f, -2.94f)
                reflectiveCurveToRelative(0.1f, -0.08f, 0.23f, -0.18f)
                lineToRelative(1.47f, -1.16f)
                lineToRelative(0.01f, 0.02f)
                curveToRelative(-0.03f, -0.24f, -0.05f, -0.47f, -0.05f, -0.71f)
                reflectiveCurveToRelative(0.02f, -0.47f, 0.05f, -0.69f)
                lineToRelative(-0.01f, 0.01f)
                lineToRelative(-1.7f, -1.34f)
                lineToRelative(1.7f, -2.95f)
                lineToRelative(2.01f, 0.81f)
                verticalLineToRelative(0.01f)
                curveToRelative(0.37f, -0.28f, 0.77f, -0.52f, 1.2f, -0.7f)
                horizontalLineToRelative(-0.01f)
                lineTo(10.3f, 5f)
                horizontalLineToRelative(3.41f)
                lineToRelative(0.3f, 2.15f)
                horizontalLineTo(14f)
                curveToRelative(0.43f, 0.18f, 0.83f, 0.42f, 1.2f, 0.7f)
                verticalLineToRelative(-0.01f)
                lineToRelative(2.01f, -0.81f)
                lineToRelative(1.7f, 2.95f)
                lineToRelative(-1.71f, 1.34f)
                lineToRelative(-0.01f, -0.01f)
                curveToRelative(0.04f, 0.22f, 0.06f, 0.45f, 0.06f, 0.69f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.55f, 12f)
                arcToRelative(2.45f, 2.45f, 0f, true, false, 4.9f, 0f)
                arcToRelative(2.45f, 2.45f, 0f, true, false, -4.9f, 0f)
                close()
            }
        }.build()
        return _SettingsApplications!!
    }

@Suppress("ObjectPropertyName")
private var _SettingsApplications: ImageVector? = null
