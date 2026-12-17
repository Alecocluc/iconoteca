package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Planet32: ImageVector
    get() {
        if (_Planet32 != null) {
            return _Planet32!!
        }
        _Planet32 = ImageVector.Builder(
            name = "Planet32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.85f, 11.55f)
                arcToRelative(12f, 12f, 0f, false, true, 21.79f, -1.1f)
                curveToRelative(-1.2f, 0.01f, -2.42f, 0.2f, -3.54f, 0.45f)
                curveToRelative(-3.24f, 0.72f, -6.5f, 2.12f, -7.88f, 2.71f)
                lineToRelative(-0.37f, 0.16f)
                curveToRelative(-1.39f, 0.6f, -4.28f, 1.84f, -7.03f, 2.45f)
                arcToRelative(9.8f, 9.8f, 0f, false, true, -3.45f, 0.28f)
                arcToRelative(2.7f, 2.7f, 0f, false, true, -0.36f, -0.08f)
                arcToRelative(12.22f, 12.22f, 0f, false, true, 0.2f, -2.65f)
                curveToRelative(-0.48f, 0.19f, -0.95f, 0.46f, -1.35f, 0.8f)
                curveToRelative(-0.77f, 0.66f, -1.02f, 1.36f, -0.74f, 2.06f)
                curveToRelative(0.3f, 0.74f, 0.92f, 1.18f, 1.97f, 1.35f)
                curveToRelative(1.1f, 0.18f, 2.5f, 0.04f, 4.03f, -0.3f)
                arcToRelative(43.37f, 43.37f, 0f, false, false, 7.32f, -2.53f)
                lineToRelative(0.32f, -0.14f)
                arcToRelative(45.28f, 45.28f, 0f, false, true, 7.68f, -2.64f)
                curveToRelative(1.62f, -0.36f, 3.32f, -0.56f, 4.79f, -0.32f)
                curveToRelative(1.5f, 0.24f, 2.87f, 0.98f, 3.5f, 2.58f)
                curveToRelative(0.73f, 1.8f, -0.18f, 3.36f, -1.3f, 4.32f)
                arcToRelative(6.78f, 6.78f, 0f, false, true, -3.28f, 1.5f)
                arcToRelative(12f, 12f, 0f, false, true, -21.79f, 1.1f)
                arcToRelative(17.8f, 17.8f, 0f, false, false, 3.54f, -0.45f)
                curveToRelative(3.24f, -0.72f, 6.5f, -2.12f, 7.88f, -2.71f)
                lineToRelative(0.37f, -0.16f)
                curveToRelative(1.39f, -0.6f, 4.28f, -1.84f, 7.03f, -2.45f)
                arcToRelative(9.79f, 9.79f, 0f, false, true, 3.45f, -0.28f)
                curveToRelative(0.15f, 0.02f, 0.27f, 0.05f, 0.36f, 0.08f)
                arcToRelative(12.32f, 12.32f, 0f, false, true, -0.2f, 2.63f)
                arcToRelative(4.8f, 4.8f, 0f, false, false, 1.33f, -0.78f)
                curveToRelative(0.79f, -0.67f, 1.03f, -1.37f, 0.76f, -2.06f)
                curveToRelative(-0.3f, -0.74f, -0.92f, -1.18f, -1.98f, -1.35f)
                curveToRelative(-1.09f, -0.18f, -2.5f, -0.04f, -4.03f, 0.3f)
                curveToRelative(-2.94f, 0.65f, -5.98f, 1.95f, -7.34f, 2.54f)
                lineToRelative(-0.32f, 0.13f)
                arcToRelative(45.2f, 45.2f, 0f, false, true, -7.66f, 2.64f)
                curveToRelative(-1.62f, 0.36f, -3.32f, 0.56f, -4.78f, 0.32f)
                curveToRelative(-1.5f, -0.24f, -2.87f, -0.98f, -3.5f, -2.58f)
                curveToRelative(-0.72f, -1.8f, 0.16f, -3.35f, 1.28f, -4.32f)
                arcToRelative(6.7f, 6.7f, 0f, false, true, 3.3f, -1.5f)
                close()
            }
        }.build()
        return _Planet32!!
    }

@Suppress("ObjectPropertyName")
private var _Planet32: ImageVector? = null
