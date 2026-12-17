package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Planet16: ImageVector
    get() {
        if (_Planet16 != null) {
            return _Planet16!!
        }
        _Planet16 = ImageVector.Builder(
            name = "Planet16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 3f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, 5.23f)
                lineToRelative(-0.17f, 0.01f)
                curveToRelative(-0.36f, 0.02f, -0.56f, -0.03f, -0.66f, -0.08f)
                horizontalLineToRelative(-0.01f)
                arcTo(0.6f, 0.6f, 0f, false, true, 2f, 8.03f)
                verticalLineTo(8f)
                curveToRelative(0f, -0.32f, 0.02f, -0.63f, 0.07f, -0.94f)
                curveToRelative(-0.43f, 0.13f, -0.8f, 0.44f, -0.98f, 0.78f)
                curveToRelative(-0.1f, 0.2f, -0.11f, 0.4f, -0.04f, 0.58f)
                curveToRelative(0.06f, 0.18f, 0.25f, 0.42f, 0.67f, 0.63f)
                curveToRelative(0.61f, 0.31f, 1.57f, 0.24f, 2.73f, -0.1f)
                curveToRelative(1.13f, -0.34f, 2.32f, -0.9f, 3.32f, -1.4f)
                curveToRelative(1f, -0.5f, 2.27f, -1.1f, 3.5f, -1.45f)
                curveToRelative(1.18f, -0.36f, 2.47f, -0.54f, 3.45f, -0.05f)
                curveToRelative(0.6f, 0.3f, 1f, 0.7f, 1.17f, 1.17f)
                curveToRelative(0.19f, 0.48f, 0.12f, 0.97f, -0.09f, 1.38f)
                arcToRelative(2.65f, 2.65f, 0f, false, true, -2.14f, 1.4f)
                arcToRelative(6f, 6f, 0f, false, true, -10.73f, 1.22f)
                curveToRelative(0.4f, -0.02f, 0.78f, -0.07f, 1.14f, -0.13f)
                arcToRelative(5f, 5f, 0f, false, false, 8.92f, -3.32f)
                lineToRelative(0.18f, -0.02f)
                curveToRelative(0.27f, 0f, 0.45f, 0.02f, 0.57f, 0.05f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 0.1f, 0.05f)
                curveToRelative(0.08f, 0.04f, 0.13f, 0.08f, 0.16f, 0.11f)
                verticalLineTo(8f)
                curveToRelative(0f, 0.32f, -0.02f, 0.63f, -0.07f, 0.94f)
                curveToRelative(0.43f, -0.13f, 0.81f, -0.44f, 0.98f, -0.78f)
                curveToRelative(0.1f, -0.2f, 0.12f, -0.4f, 0.05f, -0.58f)
                curveToRelative(-0.07f, -0.18f, -0.25f, -0.42f, -0.68f, -0.63f)
                curveToRelative(-0.61f, -0.3f, -1.57f, -0.24f, -2.73f, 0.1f)
                curveToRelative(-1.14f, 0.34f, -2.33f, 0.9f, -3.33f, 1.4f)
                curveToRelative(-1f, 0.5f, -2.27f, 1.1f, -3.49f, 1.45f)
                curveToRelative(-1.18f, 0.36f, -2.48f, 0.54f, -3.46f, 0.05f)
                curveTo(0.7f, 9.65f, 0.3f, 9.25f, 0.11f, 8.78f)
                curveTo(-0.07f, 8.3f, -0.01f, 7.8f, 0.2f, 7.4f)
                arcTo(2.64f, 2.64f, 0f, false, true, 2.34f, 6f)
                arcToRelative(6f, 6f, 0f, false, true, 10.73f, -1.22f)
                curveToRelative(-0.4f, 0.02f, -0.78f, 0.06f, -1.14f, 0.13f)
                arcTo(5f, 5f, 0f, false, false, 8f, 3f)
                close()
            }
        }.build()
        return _Planet16!!
    }

@Suppress("ObjectPropertyName")
private var _Planet16: ImageVector? = null
