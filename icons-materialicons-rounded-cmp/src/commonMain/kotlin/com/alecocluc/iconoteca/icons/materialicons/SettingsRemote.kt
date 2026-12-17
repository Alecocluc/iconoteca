package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SettingsRemote: ImageVector
    get() {
        if (_SettingsRemote != null) {
            return _SettingsRemote!!
        }
        _SettingsRemote = ImageVector.Builder(
            name = "SettingsRemote",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 9f)
                horizontalLineTo(9f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(6f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineTo(10f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                close()
                moveToRelative(-3f, 5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.5f)
                close()
                moveTo(7.82f, 6.82f)
                curveToRelative(0.35f, 0.35f, 0.9f, 0.38f, 1.3f, 0.1f)
                curveTo(9.93f, 6.34f, 10.93f, 6f, 12f, 6f)
                curveToRelative(1.07f, 0f, 2.07f, 0.34f, 2.88f, 0.91f)
                curveToRelative(0.4f, 0.28f, 0.95f, 0.26f, 1.3f, -0.09f)
                curveToRelative(0.43f, -0.43f, 0.39f, -1.15f, -0.09f, -1.5f)
                arcTo(6.959f, 6.959f, 0f, false, false, 12f, 4f)
                curveToRelative(-1.53f, 0f, -2.94f, 0.49f, -4.09f, 1.32f)
                curveToRelative(-0.49f, 0.35f, -0.52f, 1.07f, -0.09f, 1.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(9.36f, 0f, 6.94f, 0.93f, 5.05f, 2.47f)
                curveToRelative(-0.46f, 0.38f, -0.5f, 1.07f, -0.08f, 1.49f)
                curveToRelative(0.36f, 0.36f, 0.93f, 0.39f, 1.32f, 0.07f)
                arcTo(9.034f, 9.034f, 0f, false, true, 12f, 2f)
                curveToRelative(2.17f, 0f, 4.16f, 0.77f, 5.7f, 2.04f)
                curveToRelative(0.39f, 0.32f, 0.96f, 0.29f, 1.32f, -0.07f)
                curveToRelative(0.42f, -0.42f, 0.38f, -1.11f, -0.08f, -1.49f)
                curveTo(17.06f, 0.93f, 14.64f, 0f, 12f, 0f)
                close()
            }
        }.build()
        return _SettingsRemote!!
    }

@Suppress("ObjectPropertyName")
private var _SettingsRemote: ImageVector? = null
