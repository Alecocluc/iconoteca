package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SettingsApplications: ImageVector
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
                moveTo(10f, 12f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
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
                moveToRelative(-3.25f, 9f)
                curveToRelative(0f, 0.22f, -0.03f, 0.42f, -0.06f, 0.63f)
                lineToRelative(0.84f, 0.73f)
                curveToRelative(0.18f, 0.16f, 0.22f, 0.42f, 0.1f, 0.63f)
                lineToRelative(-0.59f, 1.02f)
                curveToRelative(-0.12f, 0.21f, -0.37f, 0.3f, -0.59f, 0.22f)
                lineToRelative(-1.06f, -0.36f)
                curveToRelative(-0.32f, 0.27f, -0.68f, 0.48f, -1.08f, 0.63f)
                lineToRelative(-0.22f, 1.09f)
                curveToRelative(-0.05f, 0.23f, -0.25f, 0.4f, -0.49f, 0.4f)
                horizontalLineToRelative(-1.18f)
                curveToRelative(-0.24f, 0f, -0.44f, -0.17f, -0.49f, -0.4f)
                lineToRelative(-0.22f, -1.09f)
                curveToRelative(-0.4f, -0.15f, -0.76f, -0.36f, -1.08f, -0.63f)
                lineToRelative(-1.06f, 0.36f)
                arcToRelative(0.496f, 0.496f, 0f, false, true, -0.59f, -0.22f)
                lineToRelative(-0.59f, -1.02f)
                arcToRelative(0.503f, 0.503f, 0f, false, true, 0.1f, -0.63f)
                lineToRelative(0.84f, -0.73f)
                curveToRelative(-0.05f, -0.21f, -0.08f, -0.41f, -0.08f, -0.63f)
                reflectiveCurveToRelative(0.03f, -0.42f, 0.06f, -0.63f)
                lineToRelative(-0.84f, -0.73f)
                arcToRelative(0.503f, 0.503f, 0f, false, true, -0.1f, -0.63f)
                lineToRelative(0.59f, -1.02f)
                curveToRelative(0.12f, -0.21f, 0.37f, -0.3f, 0.59f, -0.22f)
                lineToRelative(1.06f, 0.36f)
                curveToRelative(0.32f, -0.27f, 0.68f, -0.48f, 1.08f, -0.63f)
                lineToRelative(0.22f, -1.09f)
                curveToRelative(0.06f, -0.24f, 0.26f, -0.41f, 0.5f, -0.41f)
                horizontalLineToRelative(1.18f)
                curveToRelative(0.24f, 0f, 0.44f, 0.17f, 0.49f, 0.4f)
                lineToRelative(0.22f, 1.09f)
                curveToRelative(0.4f, 0.15f, 0.76f, 0.36f, 1.08f, 0.63f)
                lineToRelative(1.06f, -0.36f)
                curveToRelative(0.23f, -0.08f, 0.47f, 0.02f, 0.59f, 0.22f)
                lineToRelative(0.59f, 1.02f)
                curveToRelative(0.12f, 0.21f, 0.08f, 0.47f, -0.1f, 0.63f)
                lineToRelative(-0.84f, 0.73f)
                curveToRelative(0.04f, 0.22f, 0.07f, 0.42f, 0.07f, 0.64f)
                close()
            }
        }.build()
        return _SettingsApplications!!
    }

@Suppress("ObjectPropertyName")
private var _SettingsApplications: ImageVector? = null
