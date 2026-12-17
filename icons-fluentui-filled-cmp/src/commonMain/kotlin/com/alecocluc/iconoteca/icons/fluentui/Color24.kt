package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Color24: ImageVector
    get() {
        if (_Color24 != null) {
            return _Color24!!
        }
        _Color24 = ImageVector.Builder(
            name = "Color24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.84f, 5.86f)
                curveTo(6.78f, 1.94f, 12.87f, 0.8f, 17.2f, 3.5f)
                curveToRelative(4.28f, 2.66f, 5.86f, 7.77f, 4.1f, 12.57f)
                curveToRelative(-1.65f, 4.54f, -6.01f, 6.33f, -9.16f, 4.05f)
                curveToRelative(-1.17f, -0.85f, -1.63f, -1.92f, -1.85f, -3.66f)
                lineToRelative(-0.1f, -0.99f)
                lineToRelative(-0.05f, -0.4f)
                curveToRelative(-0.12f, -0.93f, -0.31f, -1.35f, -0.7f, -1.57f)
                curveToRelative(-0.54f, -0.3f, -0.9f, -0.3f, -1.6f, -0.03f)
                lineToRelative(-0.35f, 0.14f)
                lineToRelative(-0.18f, 0.08f)
                curveToRelative(-1.01f, 0.44f, -1.69f, 0.6f, -2.54f, 0.42f)
                lineToRelative(-0.2f, -0.05f)
                lineToRelative(-0.17f, -0.04f)
                curveToRelative(-2.78f, -0.87f, -3.2f, -4.65f, -0.56f, -8.16f)
                close()
                moveToRelative(12.93f, 4.72f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.41f, -0.65f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.41f, 0.65f)
                close()
                moveToRelative(0.5f, 3.49f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.4f, -0.65f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.4f, 0.65f)
                close()
                moveToRelative(-2.48f, -6.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.41f, -0.64f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.41f, 0.65f)
                close()
                moveToRelative(-0.03f, 9f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.41f, -0.64f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.41f, 0.65f)
                close()
                moveToRelative(-3.5f, -9.96f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.42f, -0.65f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.42f, 0.65f)
                close()
            }
        }.build()
        return _Color24!!
    }

@Suppress("ObjectPropertyName")
private var _Color24: ImageVector? = null
