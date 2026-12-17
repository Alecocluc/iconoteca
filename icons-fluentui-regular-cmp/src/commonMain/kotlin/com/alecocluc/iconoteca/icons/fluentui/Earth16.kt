package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Earth16: ImageVector
    get() {
        if (_Earth16 != null) {
            return _Earth16!!
        }
        _Earth16 = ImageVector.Builder(
            name = "Earth16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 8f)
                arcToRelative(7f, 7f, 0f, true, true, 14f, 0f)
                arcTo(7f, 7f, 0f, false, true, 1f, 8f)
                close()
                moveToRelative(7f, -6f)
                horizontalLineToRelative(-0.05f)
                curveToRelative(0.09f, 0.18f, 0.19f, 0.4f, 0.28f, 0.63f)
                curveToRelative(0.24f, 0.65f, 0.46f, 1.6f, 0.07f, 2.43f)
                curveToRelative(-0.36f, 0.77f, -0.98f, 0.97f, -1.45f, 1.1f)
                horizontalLineToRelative(-0.07f)
                curveToRelative(-0.45f, 0.13f, -0.64f, 0.17f, -0.77f, 0.38f)
                curveToRelative(-0.13f, 0.2f, -0.1f, 0.43f, 0.04f, 0.9f)
                lineToRelative(0.03f, 0.1f)
                curveToRelative(0.06f, 0.19f, 0.13f, 0.4f, 0.16f, 0.6f)
                curveToRelative(0.04f, 0.26f, 0.06f, 0.58f, -0.1f, 0.89f)
                curveToRelative(-0.16f, 0.3f, -0.38f, 0.51f, -0.63f, 0.65f)
                curveToRelative(-0.23f, 0.13f, -0.47f, 0.17f, -0.66f, 0.2f)
                lineToRelative(-0.07f, 0.02f)
                curveToRelative(-0.36f, 0.06f, -0.54f, 0.1f, -0.71f, 0.28f)
                curveToRelative(-0.14f, 0.15f, -0.22f, 0.4f, -0.27f, 0.77f)
                lineToRelative(-0.05f, 0.46f)
                verticalLineToRelative(0.08f)
                lineToRelative(-0.07f, 0.53f)
                lineToRelative(-0.03f, 0.11f)
                arcToRelative(5.98f, 5.98f, 0f, false, false, 7.4f, 1.03f)
                arcToRelative(3.16f, 3.16f, 0f, false, true, -0.26f, -0.28f)
                curveToRelative(-0.23f, -0.3f, -0.54f, -0.81f, -0.43f, -1.41f)
                curveToRelative(0.05f, -0.29f, 0.2f, -0.53f, 0.35f, -0.72f)
                arcToRelative(4.98f, 4.98f, 0f, false, true, 0.62f, -0.61f)
                lineToRelative(0.32f, -0.31f)
                lineToRelative(0.12f, -0.15f)
                lineToRelative(0.04f, -0.05f)
                curveToRelative(0.05f, -0.17f, -0.01f, -0.3f, -0.09f, -0.35f)
                curveToRelative(-0.05f, -0.04f, -0.2f, -0.1f, -0.44f, 0.05f)
                lineToRelative(-0.26f, 0.16f)
                arcToRelative(0.99f, 0.99f, 0f, false, true, -0.27f, 0.12f)
                arcToRelative(0.53f, 0.53f, 0f, false, true, -0.63f, -0.36f)
                arcToRelative(0.64f, 0.64f, 0f, false, true, -0.03f, -0.2f)
                arcToRelative(1.15f, 1.15f, 0f, false, true, 0.01f, -0.19f)
                curveToRelative(0.03f, -0.21f, 0.07f, -0.52f, -0.06f, -0.98f)
                curveToRelative(-0.1f, -0.37f, -0.23f, -0.66f, -0.38f, -0.94f)
                arcToRelative(9.15f, 9.15f, 0f, false, true, -0.2f, -0.42f)
                curveToRelative(-0.08f, -0.2f, -0.18f, -0.46f, -0.16f, -0.73f)
                curveToRelative(0.02f, -0.32f, 0.18f, -0.58f, 0.44f, -0.78f)
                curveToRelative(0.32f, -0.24f, 0.72f, -0.78f, 1.06f, -1.33f)
                curveToRelative(0.17f, -0.27f, 0.31f, -0.51f, 0.41f, -0.7f)
                lineToRelative(0.02f, -0.03f)
                arcTo(5.97f, 5.97f, 0f, false, false, 8f, 2f)
                close()
                moveToRelative(4.03f, 1.56f)
                lineToRelative(-0.38f, 0.65f)
                arcToRelative(6.37f, 6.37f, 0f, false, true, -1.35f, 1.64f)
                curveToRelative(0f, 0.03f, 0f, 0.1f, 0.08f, 0.27f)
                lineToRelative(0.13f, 0.27f)
                curveToRelative(0.16f, 0.32f, 0.38f, 0.76f, 0.5f, 1.24f)
                curveToRelative(0.07f, 0.25f, 0.1f, 0.48f, 0.11f, 0.68f)
                curveToRelative(0.44f, -0.15f, 0.88f, -0.08f, 1.21f, 0.18f)
                curveToRelative(0.42f, 0.32f, 0.6f, 0.88f, 0.43f, 1.43f)
                curveToRelative(-0.07f, 0.25f, -0.25f, 0.45f, -0.39f, 0.6f)
                lineToRelative(-0.38f, 0.37f)
                arcToRelative(22.63f, 22.63f, 0f, false, false, -0.5f, 0.5f)
                arcToRelative(0.66f, 0.66f, 0f, false, false, -0.15f, 0.25f)
                curveToRelative(-0.03f, 0.17f, 0.05f, 0.38f, 0.24f, 0.61f)
                arcToRelative(2.22f, 2.22f, 0f, false, false, 0.3f, 0.32f)
                arcToRelative(5.99f, 5.99f, 0f, false, false, 0.15f, -9f)
                close()
                moveTo(2f, 8f)
                curveToRelative(0f, 1.08f, 0.29f, 2.1f, 0.79f, 2.97f)
                lineToRelative(0.01f, -0.15f)
                curveToRelative(0.06f, -0.4f, 0.17f, -0.93f, 0.54f, -1.32f)
                curveToRelative(0.41f, -0.45f, 0.92f, -0.53f, 1.24f, -0.58f)
                lineToRelative(0.1f, -0.02f)
                curveToRelative(0.17f, -0.03f, 0.27f, -0.06f, 0.36f, -0.1f)
                curveToRelative(0.06f, -0.04f, 0.14f, -0.1f, 0.21f, -0.24f)
                curveToRelative(0.01f, -0.02f, 0.03f, -0.09f, 0f, -0.24f)
                arcToRelative(28.64f, 28.64f, 0f, false, true, -0.16f, -0.58f)
                curveToRelative(-0.13f, -0.43f, -0.33f, -1.12f, 0.08f, -1.75f)
                curveToRelative(0.36f, -0.55f, 0.94f, -0.69f, 1.32f, -0.78f)
                curveToRelative(0.04f, 0f, 0.08f, -0.02f, 0.11f, -0.03f)
                curveToRelative(0.4f, -0.1f, 0.63f, -0.2f, 0.8f, -0.54f)
                curveToRelative(0.2f, -0.46f, 0.12f, -1.07f, -0.1f, -1.65f)
                arcToRelative(5.38f, 5.38f, 0f, false, false, -0.44f, -0.88f)
                arcTo(6f, 6f, 0f, false, false, 2f, 8f)
                close()
            }
        }.build()
        return _Earth16!!
    }

@Suppress("ObjectPropertyName")
private var _Earth16: ImageVector? = null
