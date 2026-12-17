package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Earth24: ImageVector
    get() {
        if (_Earth24 != null) {
            return _Earth24!!
        }
        _Earth24 = ImageVector.Builder(
            name = "Earth24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.95f, 2.05f)
                arcTo(10f, 10f, 0f, true, true, 4.1f, 18.13f)
                arcToRelative(10f, 10f, 0f, false, true, 6.83f, -16.08f)
                horizontalLineToRelative(0.02f)
                close()
                moveTo(12f, 3.5f)
                horizontalLineToRelative(-0.16f)
                curveToRelative(0.12f, 0.25f, 0.26f, 0.53f, 0.37f, 0.85f)
                curveToRelative(0.35f, 0.92f, 0.67f, 2.28f, 0.1f, 3.49f)
                curveToRelative(-0.52f, 1.11f, -1.42f, 1.4f, -2.09f, 1.57f)
                lineToRelative(-0.08f, 0.02f)
                curveToRelative(-0.66f, 0.17f, -0.9f, 0.24f, -1.1f, 0.52f)
                curveToRelative(-0.16f, 0.25f, -0.14f, 0.58f, 0.07f, 1.25f)
                lineToRelative(0.04f, 0.14f)
                curveToRelative(0.09f, 0.26f, 0.18f, 0.57f, 0.23f, 0.87f)
                curveToRelative(0.07f, 0.36f, 0.09f, 0.82f, -0.15f, 1.27f)
                curveToRelative(-0.23f, 0.45f, -0.54f, 0.75f, -0.9f, 0.95f)
                curveToRelative(-0.34f, 0.18f, -0.7f, 0.25f, -0.96f, 0.3f)
                lineToRelative(-0.09f, 0.02f)
                curveToRelative(-0.51f, 0.09f, -0.76f, 0.13f, -1f, 0.39f)
                curveToRelative(-0.19f, 0.2f, -0.3f, 0.55f, -0.38f, 1.07f)
                lineToRelative(-0.06f, 0.65f)
                verticalLineToRelative(0.12f)
                curveToRelative(-0.03f, 0.24f, -0.05f, 0.52f, -0.1f, 0.76f)
                arcToRelative(8.48f, 8.48f, 0f, false, false, 10.58f, 1.58f)
                lineToRelative(-0.31f, -0.35f)
                curveToRelative(-0.34f, -0.43f, -0.79f, -1.16f, -0.63f, -2.03f)
                curveToRelative(0.07f, -0.42f, 0.3f, -0.77f, 0.51f, -1.04f)
                curveToRelative(0.22f, -0.27f, 0.49f, -0.52f, 0.72f, -0.74f)
                lineToRelative(0.16f, -0.14f)
                curveToRelative(0.18f, -0.17f, 0.33f, -0.3f, 0.46f, -0.44f)
                curveToRelative(0.17f, -0.18f, 0.21f, -0.26f, 0.21f, -0.27f)
                curveToRelative(0.07f, -0.22f, -0.01f, -0.38f, -0.1f, -0.45f)
                arcToRelative(0.3f, 0.3f, 0f, false, false, -0.2f, -0.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.4f, 0.14f)
                arcToRelative(0.91f, 0.91f, 0f, false, true, -0.83f, 0.08f)
                curveToRelative(-0.27f, -0.1f, -0.41f, -0.31f, -0.49f, -0.43f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -0.27f, -0.77f)
                lineToRelative(-0.12f, -0.55f)
                lineToRelative(-0.04f, -0.21f)
                lineToRelative(-0.13f, -0.54f)
                lineToRelative(-0.02f, -0.04f)
                arcToRelative(6.23f, 6.23f, 0f, false, false, -0.3f, -0.42f)
                lineToRelative(-0.1f, -0.14f)
                curveToRelative(-0.16f, -0.21f, -0.36f, -0.47f, -0.52f, -0.71f)
                curveToRelative(-0.2f, -0.3f, -0.42f, -0.7f, -0.49f, -1.1f)
                arcToRelative(1.39f, 1.39f, 0f, false, true, 0.54f, -1.38f)
                arcToRelative(13f, 13f, 0f, false, false, 1.83f, -1.97f)
                curveToRelative(0.29f, -0.36f, 0.54f, -0.7f, 0.73f, -0.95f)
                arcTo(8.46f, 8.46f, 0f, false, false, 12f, 3.5f)
                close()
            }
        }.build()
        return _Earth24!!
    }

@Suppress("ObjectPropertyName")
private var _Earth24: ImageVector? = null
