package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Downloading: ImageVector
    get() {
        if (_Downloading != null) {
            return _Downloading!!
        }
        _Downloading = ImageVector.Builder(
            name = "Downloading",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.33f, 3.55f)
                curveToRelative(-0.94f, -0.6f, -1.99f, -1.04f, -3.12f, -1.3f)
                arcToRelative(0.998f, 0.998f, 0f, false, false, -1.21f, 0.98f)
                curveToRelative(0f, 0.45f, 0.3f, 0.87f, 0.74f, 0.97f)
                curveToRelative(0.91f, 0.2f, 1.77f, 0.56f, 2.53f, 1.05f)
                curveToRelative(0.39f, 0.25f, 0.89f, 0.17f, 1.22f, -0.16f)
                curveToRelative(0.45f, -0.45f, 0.38f, -1.2f, -0.16f, -1.54f)
                close()
                moveTo(20.77f, 11f)
                curveToRelative(0.64f, 0f, 1.13f, -0.59f, 0.98f, -1.21f)
                curveToRelative(-0.26f, -1.12f, -0.7f, -2.17f, -1.3f, -3.12f)
                curveToRelative(-0.34f, -0.54f, -1.1f, -0.61f, -1.55f, -0.16f)
                curveToRelative(-0.32f, 0.32f, -0.4f, 0.83f, -0.16f, 1.22f)
                curveToRelative(0.49f, 0.77f, 0.85f, 1.62f, 1.05f, 2.53f)
                arcToRelative(1f, 1f, 0f, false, false, 0.98f, 0.74f)
                close()
                moveToRelative(-1.87f, 6.49f)
                curveToRelative(0.45f, 0.45f, 1.21f, 0.38f, 1.55f, -0.15f)
                curveToRelative(0.6f, -0.94f, 1.04f, -1.99f, 1.3f, -3.11f)
                curveToRelative(0.14f, -0.62f, -0.35f, -1.21f, -0.98f, -1.21f)
                curveToRelative(-0.45f, 0f, -0.87f, 0.3f, -0.97f, 0.74f)
                curveToRelative(-0.2f, 0.91f, -0.57f, 1.76f, -1.05f, 2.53f)
                curveToRelative(-0.25f, 0.37f, -0.17f, 0.88f, 0.15f, 1.2f)
                close()
                moveTo(13f, 20.77f)
                curveToRelative(0f, 0.64f, 0.59f, 1.13f, 1.21f, 0.98f)
                curveToRelative(1.12f, -0.26f, 2.17f, -0.7f, 3.11f, -1.3f)
                curveToRelative(0.54f, -0.34f, 0.61f, -1.1f, 0.16f, -1.55f)
                curveToRelative(-0.32f, -0.32f, -0.83f, -0.4f, -1.21f, -0.15f)
                curveToRelative(-0.76f, 0.49f, -1.61f, 0.85f, -2.53f, 1.05f)
                curveToRelative(-0.44f, 0.1f, -0.74f, 0.51f, -0.74f, 0.97f)
                close()
                moveTo(13f, 12f)
                verticalLineTo(8f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(4f)
                horizontalLineTo(9.41f)
                curveToRelative(-0.89f, 0f, -1.34f, 1.08f, -0.71f, 1.71f)
                lineToRelative(2.59f, 2.59f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(2.59f, -2.59f)
                curveToRelative(0.63f, -0.63f, 0.18f, -1.71f, -0.71f, -1.71f)
                horizontalLineTo(13f)
                close()
                moveToRelative(-2f, 8.77f)
                curveToRelative(0f, 0.64f, -0.59f, 1.13f, -1.21f, 0.99f)
                curveTo(5.33f, 20.75f, 2f, 16.77f, 2f, 12f)
                reflectiveCurveToRelative(3.33f, -8.75f, 7.79f, -9.75f)
                arcToRelative(0.998f, 0.998f, 0f, false, true, 1.21f, 0.98f)
                curveToRelative(0f, 0.46f, -0.31f, 0.87f, -0.76f, 0.97f)
                curveTo(6.67f, 5f, 4f, 8.19f, 4f, 12f)
                reflectiveCurveToRelative(2.67f, 7f, 6.24f, 7.8f)
                curveToRelative(0.45f, 0.1f, 0.76f, 0.51f, 0.76f, 0.97f)
                close()
            }
        }.build()
        return _Downloading!!
    }

@Suppress("ObjectPropertyName")
private var _Downloading: ImageVector? = null
