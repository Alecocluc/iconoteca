package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Earth32: ImageVector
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
                moveTo(8.22f, 4.36f)
                arcToRelative(14f, 14f, 0f, true, true, 15.56f, 23.28f)
                arcTo(14f, 14f, 0f, false, true, 8.22f, 4.36f)
                close()
                moveTo(8.3f, 20.6f)
                curveToRelative(-0.8f, 1.07f, -0.55f, 3.11f, -0.39f, 4.24f)
                arcToRelative(11.92f, 11.92f, 0f, false, false, 14.49f, 1.28f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -1.9f, -2.42f)
                curveToRelative(-0.36f, -1.79f, 0.83f, -2.91f, 1.73f, -3.74f)
                curveToRelative(0.9f, -0.83f, 1.11f, -1.14f, 1f, -1.52f)
                arcToRelative(5f, 5f, 0f, false, false, -0.73f, 0.15f)
                arcToRelative(2.13f, 2.13f, 0f, false, true, -2.08f, -0.17f)
                arcToRelative(1.68f, 1.68f, 0f, false, true, -0.42f, -1.59f)
                arcToRelative(4f, 4f, 0f, false, false, -1.07f, -2.93f)
                curveToRelative(-0.67f, -0.95f, -1.68f, -2.39f, -0.3f, -3.64f)
                curveToRelative(1.44f, -1.3f, 2.7f, -2.77f, 3.76f, -4.4f)
                arcTo(11.92f, 11.92f, 0f, false, false, 16f, 4f)
                horizontalLineToRelative(-0.37f)
                lineToRelative(0.05f, 0.18f)
                lineToRelative(0.06f, 0.1f)
                curveToRelative(0.83f, 1.53f, 1.74f, 3.17f, 1.19f, 5.45f)
                curveToRelative(-0.44f, 1.82f, -2.14f, 2.4f, -3.4f, 2.83f)
                lineToRelative(-0.04f, 0.01f)
                curveToRelative(-0.43f, 0.11f, -0.85f, 0.3f, -1.23f, 0.53f)
                curveToRelative(-0.5f, 0.67f, -0.36f, 1.34f, -0.1f, 2.34f)
                arcToRelative(3.64f, 3.64f, 0f, false, true, -0.16f, 3.11f)
                arcToRelative(2.62f, 2.62f, 0f, false, true, -2f, 1.13f)
                arcToRelative(2f, 2f, 0f, false, false, -1.7f, 0.92f)
                close()
            }
        }.build()
        return _Earth32!!
    }

@Suppress("ObjectPropertyName")
private var _Earth32: ImageVector? = null
