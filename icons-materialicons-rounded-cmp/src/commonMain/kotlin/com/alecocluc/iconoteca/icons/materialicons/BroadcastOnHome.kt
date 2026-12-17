package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.BroadcastOnHome: ImageVector
    get() {
        if (_BroadcastOnHome != null) {
            return _BroadcastOnHome!!
        }
        _BroadcastOnHome = ImageVector.Builder(
            name = "BroadcastOnHome",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 6f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(5f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(2.59f)
                curveToRelative(0.73f, 0.29f, 1.4f, 0.69f, 2f, 1.17f)
                verticalLineTo(6f)
                close()
                moveTo(8f, 9f)
                horizontalLineTo(3f)
                curveToRelative(-0.5f, 0f, -1f, 0.5f, -1f, 1f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.5f, 0.5f, 1f, 1f, 1f)
                horizontalLineToRelative(5f)
                curveToRelative(0.5f, 0f, 1f, -0.5f, 1f, -1f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -0.5f, -0.5f, -1f, -1f, -1f)
                close()
                moveToRelative(-1f, 9f)
                horizontalLineTo(4f)
                verticalLineToRelative(-7f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(7f)
                close()
                moveToRelative(10.75f, -1.03f)
                curveToRelative(0.3f, -0.23f, 0.5f, -0.57f, 0.5f, -0.97f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.5f, 0f)
                curveToRelative(0f, 0.4f, 0.2f, 0.75f, 0.5f, 0.97f)
                verticalLineToRelative(4.28f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                reflectiveCurveToRelative(0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-4.28f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.54f, 13.56f)
                curveToRelative(0.98f, 0.21f, 1.76f, 1.03f, 1.93f, 2.02f)
                curveToRelative(0.11f, 0.64f, -0.03f, 1.25f, -0.34f, 1.74f)
                arcToRelative(0.73f, 0.73f, 0f, false, false, 0.12f, 0.91f)
                curveToRelative(0.34f, 0.33f, 0.9f, 0.29f, 1.16f, -0.12f)
                curveToRelative(0.51f, -0.82f, 0.73f, -1.83f, 0.53f, -2.9f)
                curveToRelative(-0.3f, -1.56f, -1.56f, -2.83f, -3.12f, -3.13f)
                arcTo(4.009f, 4.009f, 0f, false, false, 13f, 16f)
                curveToRelative(0f, 0.78f, 0.22f, 1.5f, 0.6f, 2.11f)
                curveToRelative(0.25f, 0.41f, 0.83f, 0.46f, 1.16f, 0.12f)
                curveToRelative(0.24f, -0.24f, 0.29f, -0.63f, 0.11f, -0.92f)
                arcTo(2.44f, 2.44f, 0f, false, true, 14.5f, 16f)
                curveToRelative(0f, -1.55f, 1.43f, -2.78f, 3.04f, -2.44f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.25f, 9.54f)
                curveToRelative(-2.94f, 0.33f, -5.32f, 2.68f, -5.69f, 5.61f)
                curveToRelative(-0.23f, 1.82f, 0.29f, 3.51f, 1.3f, 4.82f)
                curveToRelative(0.27f, 0.35f, 0.8f, 0.37f, 1.12f, 0.06f)
                curveToRelative(0.27f, -0.27f, 0.28f, -0.7f, 0.05f, -1f)
                arcToRelative(4.99f, 4.99f, 0f, false, true, -0.95f, -3.89f)
                arcToRelative(4.993f, 4.993f, 0f, false, true, 3.98f, -4.05f)
                curveTo(19.22f, 10.5f, 22f, 12.93f, 22f, 16f)
                curveToRelative(0f, 1.13f, -0.38f, 2.18f, -1.02f, 3.02f)
                curveToRelative(-0.23f, 0.3f, -0.21f, 0.73f, 0.06f, 1f)
                curveToRelative(0.31f, 0.31f, 0.84f, 0.3f, 1.11f, -0.06f)
                arcTo(6.423f, 6.423f, 0f, false, false, 23.5f, 16f)
                curveToRelative(0f, -3.84f, -3.33f, -6.9f, -7.25f, -6.46f)
                close()
            }
        }.build()
        return _BroadcastOnHome!!
    }

@Suppress("ObjectPropertyName")
private var _BroadcastOnHome: ImageVector? = null
