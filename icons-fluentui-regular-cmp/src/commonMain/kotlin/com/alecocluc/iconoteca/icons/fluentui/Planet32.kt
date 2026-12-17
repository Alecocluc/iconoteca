package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Planet32: ImageVector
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
                moveTo(16f, 6f)
                arcToRelative(10f, 10f, 0f, false, false, -9.99f, 10.51f)
                arcToRelative(6.54f, 6.54f, 0f, false, true, -2f, -0.1f)
                arcToRelative(12.22f, 12.22f, 0f, false, true, 0.2f, -2.63f)
                curveToRelative(-0.48f, 0.18f, -0.95f, 0.45f, -1.35f, 0.8f)
                curveToRelative(-0.77f, 0.65f, -1.01f, 1.35f, -0.74f, 2.05f)
                curveToRelative(0.3f, 0.74f, 0.92f, 1.18f, 1.98f, 1.35f)
                curveToRelative(1.09f, 0.18f, 2.5f, 0.04f, 4.02f, -0.3f)
                arcToRelative(43.37f, 43.37f, 0f, false, false, 7.32f, -2.53f)
                lineToRelative(0.32f, -0.14f)
                arcToRelative(45.28f, 45.28f, 0f, false, true, 7.68f, -2.64f)
                curveToRelative(1.62f, -0.36f, 3.33f, -0.56f, 4.79f, -0.32f)
                curveToRelative(1.5f, 0.24f, 2.88f, 0.98f, 3.51f, 2.58f)
                curveToRelative(0.72f, 1.8f, -0.2f, 3.36f, -1.32f, 4.32f)
                arcToRelative(6.78f, 6.78f, 0f, false, true, -3.27f, 1.5f)
                arcToRelative(12f, 12f, 0f, false, true, -21.79f, 1.1f)
                arcToRelative(15.6f, 15.6f, 0f, false, false, 2.2f, -0.2f)
                arcToRelative(10f, 10f, 0f, false, false, 18.43f, -5.86f)
                arcToRelative(6.54f, 6.54f, 0f, false, true, 2f, 0.1f)
                arcToRelative(12.32f, 12.32f, 0f, false, true, -0.2f, 2.62f)
                arcToRelative(4.8f, 4.8f, 0f, false, false, 1.34f, -0.78f)
                curveToRelative(0.78f, -0.67f, 1.03f, -1.37f, 0.75f, -2.06f)
                curveToRelative(-0.3f, -0.74f, -0.92f, -1.18f, -1.97f, -1.35f)
                curveToRelative(-1.1f, -0.18f, -2.5f, -0.04f, -4.04f, 0.3f)
                arcToRelative(43.45f, 43.45f, 0f, false, false, -7.34f, 2.54f)
                lineToRelative(-0.32f, 0.13f)
                arcToRelative(45.2f, 45.2f, 0f, false, true, -7.65f, 2.64f)
                curveToRelative(-1.62f, 0.36f, -3.33f, 0.56f, -4.79f, 0.32f)
                curveToRelative(-1.5f, -0.24f, -2.88f, -0.98f, -3.51f, -2.57f)
                curveToRelative(-0.72f, -1.8f, 0.18f, -3.36f, 1.3f, -4.33f)
                arcToRelative(6.7f, 6.7f, 0f, false, true, 3.3f, -1.5f)
                arcToRelative(12f, 12f, 0f, false, true, 21.78f, -1.1f)
                curveToRelative(-0.73f, 0f, -1.47f, 0.08f, -2.2f, 0.2f)
                arcTo(10f, 10f, 0f, false, false, 16f, 6f)
                close()
            }
        }.build()
        return _Planet32!!
    }

@Suppress("ObjectPropertyName")
private var _Planet32: ImageVector? = null
