package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Color32: ImageVector
    get() {
        if (_Color32 != null) {
            return _Color32!!
        }
        _Color32 = ImageVector.Builder(
            name = "Color32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 8f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(7.5f, 0.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveToRelative(1.5f, 6.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(1.5f, 4.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveTo(20.5f, 25f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveTo(15.8f, 2f)
                curveTo(11.5f, 2f, 7.6f, 4.21f, 5.08f, 7.05f)
                curveToRelative(-2.5f, 2.82f, -3.78f, 6.41f, -2.52f, 9.18f)
                curveToRelative(0.33f, 0.74f, 0.74f, 1.3f, 1.2f, 1.67f)
                curveToRelative(0.49f, 0.38f, 1.01f, 0.57f, 1.55f, 0.62f)
                curveToRelative(1.05f, 0.1f, 2.16f, -0.31f, 3.15f, -0.71f)
                lineToRelative(0.4f, -0.17f)
                arcToRelative(9.57f, 9.57f, 0f, false, true, 2.38f, -0.76f)
                curveToRelative(0.4f, -0.05f, 0.73f, -0.01f, 1.02f, 0.12f)
                curveToRelative(0.29f, 0.13f, 0.58f, 0.36f, 0.85f, 0.8f)
                curveToRelative(0.41f, 0.66f, 0.66f, 1.56f, 0.87f, 2.62f)
                curveToRelative(0.08f, 0.38f, 0.15f, 0.8f, 0.22f, 1.21f)
                curveToRelative(0.13f, 0.7f, 0.26f, 1.44f, 0.42f, 2.13f)
                arcToRelative(8.74f, 8.74f, 0f, false, false, 1.3f, 3.16f)
                arcToRelative(4.86f, 4.86f, 0f, false, false, 3.02f, 1.93f)
                curveToRelative(2.73f, 0.6f, 5.53f, -0.65f, 7.61f, -2.95f)
                arcToRelative(14.42f, 14.42f, 0f, false, false, 3.51f, -9.65f)
                curveTo(30.05f, 8.38f, 23.68f, 2f, 15.81f, 2f)
                close()
                moveTo(3.47f, 15.82f)
                curveToRelative(-1.02f, -2.24f, -0.05f, -5.4f, 2.35f, -8.1f)
                curveTo(8.2f, 5.05f, 11.83f, 3f, 15.81f, 3f)
                curveToRelative(7.31f, 0f, 13.24f, 5.93f, 13.24f, 13.25f)
                curveToRelative(0f, 3.67f, -1.33f, 6.85f, -3.25f, 8.97f)
                curveToRelative(-1.92f, 2.13f, -4.38f, 3.15f, -6.66f, 2.65f)
                arcToRelative(3.86f, 3.86f, 0f, false, true, -2.42f, -1.54f)
                arcToRelative(7.77f, 7.77f, 0f, false, true, -1.14f, -2.8f)
                curveToRelative(-0.16f, -0.67f, -0.27f, -1.34f, -0.4f, -2.02f)
                curveToRelative(-0.07f, -0.42f, -0.14f, -0.85f, -0.23f, -1.28f)
                arcToRelative(8.94f, 8.94f, 0f, false, false, -1f, -2.96f)
                arcToRelative(2.93f, 2.93f, 0f, false, false, -1.3f, -1.19f)
                arcToRelative(2.93f, 2.93f, 0f, false, false, -1.53f, -0.2f)
                curveToRelative(-0.87f, 0.1f, -1.8f, 0.49f, -2.66f, 0.84f)
                lineToRelative(-0.39f, 0.16f)
                curveToRelative(-1.01f, 0.41f, -1.9f, 0.72f, -2.67f, 0.65f)
                curveToRelative(-0.37f, -0.04f, -0.7f, -0.16f, -1.02f, -0.41f)
                arcToRelative(3.43f, 3.43f, 0f, false, true, -0.92f, -1.3f)
                close()
            }
        }.build()
        return _Color32!!
    }

@Suppress("ObjectPropertyName")
private var _Color32: ImageVector? = null
