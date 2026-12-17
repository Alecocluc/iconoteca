package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Earth32: ImageVector
    get() {
        if (_Earth32 != null) {
            return _Earth32!!
        }
        _Earth32 = ImageVector.Builder(
            name = "Earth32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 2f)
                arcToRelative(14f, 14f, 0f, true, false, 0f, 28f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, -28f)
                close()
                moveToRelative(-2.51f, 2.27f)
                lineToRelative(0.49f, 0.9f)
                curveToRelative(0.76f, 1.36f, 1.43f, 2.53f, 1f, 4.1f)
                curveToRelative(-0.17f, 0.68f, -1f, 1f, -2.14f, 1.4f)
                curveToRelative(-0.82f, 0.2f, -1.56f, 0.62f, -2.14f, 1.23f)
                arcToRelative(4.31f, 4.31f, 0f, false, false, -0.43f, 4f)
                curveToRelative(0.19f, 0.74f, 0.3f, 1.2f, 0.1f, 1.5f)
                curveToRelative(-0.2f, 0.3f, -0.15f, 0.18f, -0.68f, 0.25f)
                arcToRelative(3.94f, 3.94f, 0f, false, false, -3f, 1.7f)
                curveToRelative(-0.58f, 0.84f, -0.9f, 1.82f, -0.93f, 2.84f)
                arcToRelative(11.85f, 11.85f, 0f, false, true, 0.91f, -13.73f)
                arcToRelative(12f, 12f, 0f, false, true, 6.82f, -4.19f)
                close()
                moveTo(7.91f, 24.84f)
                curveToRelative(-0.16f, -1.13f, -0.41f, -3.17f, 0.39f, -4.24f)
                arcToRelative(2f, 2f, 0f, false, true, 1.7f, -0.92f)
                arcToRelative(2.62f, 2.62f, 0f, false, false, 2f, -1.13f)
                arcToRelative(3.64f, 3.64f, 0f, false, false, 0.16f, -3.11f)
                curveToRelative(-0.26f, -1f, -0.4f, -1.67f, 0.1f, -2.34f)
                curveToRelative(0.38f, -0.24f, 0.8f, -0.42f, 1.23f, -0.53f)
                curveToRelative(1.27f, -0.43f, 3f, -1f, 3.44f, -2.84f)
                curveToRelative(0.56f, -2.33f, -0.4f, -4f, -1.25f, -5.55f)
                lineTo(15.63f, 4f)
                horizontalLineTo(16f)
                curveToRelative(2.26f, 0f, 4.48f, 0.65f, 6.39f, 1.86f)
                arcToRelative(21.74f, 21.74f, 0f, false, true, -3.76f, 4.4f)
                curveToRelative(-1.38f, 1.25f, -0.37f, 2.69f, 0.3f, 3.64f)
                arcTo(4f, 4f, 0f, false, true, 20f, 16.83f)
                arcToRelative(1.68f, 1.68f, 0f, false, false, 0.42f, 1.59f)
                arcToRelative(2.13f, 2.13f, 0f, false, false, 2.08f, 0.17f)
                arcToRelative(5f, 5f, 0f, false, true, 0.73f, -0.15f)
                curveToRelative(0.11f, 0.38f, -0.1f, 0.69f, -1f, 1.52f)
                curveToRelative(-0.9f, 0.83f, -2.09f, 1.95f, -1.73f, 3.74f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 1.9f, 2.42f)
                arcToRelative(11.92f, 11.92f, 0f, false, true, -14.49f, -1.28f)
                close()
                moveToRelative(16.2f, 0f)
                lineToRelative(-0.39f, -0.25f)
                curveToRelative(-0.7f, -0.42f, -1.13f, -0.72f, -1.24f, -1.27f)
                curveToRelative(-0.11f, -0.55f, 0.25f, -1.05f, 1.14f, -1.88f)
                curveToRelative(0.89f, -0.83f, 2.13f, -2f, 1.47f, -3.77f)
                curveToRelative(-0.61f, -1.61f, -2.29f, -1.2f, -3.05f, -1f)
                arcToRelative(6.18f, 6.18f, 0f, false, false, -1.47f, -3.9f)
                curveToRelative(-0.25f, -0.3f, -0.45f, -0.64f, -0.6f, -1f)
                arcToRelative(23.31f, 23.31f, 0f, false, false, 4f, -4.67f)
                arcToRelative(11.95f, 11.95f, 0f, false, true, 0.12f, 17.75f)
                lineToRelative(0.02f, -0.01f)
                close()
            }
        }.build()
        return _Earth32!!
    }

@Suppress("ObjectPropertyName")
private var _Earth32: ImageVector? = null
