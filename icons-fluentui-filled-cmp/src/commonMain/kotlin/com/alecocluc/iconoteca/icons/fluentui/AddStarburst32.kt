package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AddStarburst32: ImageVector
    get() {
        if (_AddStarburst32 != null) {
            return _AddStarburst32!!
        }
        _AddStarburst32 = ImageVector.Builder(
            name = "AddStarburst32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.02f, 30.5f)
                curveToRelative(0.24f, 0.3f, 0.6f, 0.48f, 0.99f, 0.48f)
                lineToRelative(-0.02f, 0.02f)
                curveToRelative(0.39f, 0f, 0.75f, -0.17f, 1f, -0.48f)
                lineToRelative(2.15f, -2.78f)
                lineToRelative(3.26f, 1.33f)
                curveToRelative(0.35f, 0.14f, 0.75f, 0.11f, 1.1f, -0.08f)
                curveToRelative(0.33f, -0.19f, 0.56f, -0.53f, 0.6f, -0.91f)
                lineToRelative(0.49f, -3.49f)
                lineToRelative(3.49f, -0.48f)
                curveToRelative(0.38f, -0.06f, 0.72f, -0.28f, 0.9f, -0.62f)
                curveToRelative(0.2f, -0.33f, 0.24f, -0.73f, 0.09f, -1.1f)
                lineToRelative(-1.33f, -3.25f)
                lineToRelative(2.78f, -2.16f)
                arcToRelative(1.27f, 1.27f, 0f, false, false, 0f, -1.98f)
                lineToRelative(-2.78f, -2.16f)
                lineToRelative(1.32f, -3.26f)
                curveToRelative(0.15f, -0.36f, 0.12f, -0.76f, -0.07f, -1.1f)
                arcToRelative(1.23f, 1.23f, 0f, false, false, -0.91f, -0.61f)
                lineToRelative(-3.48f, -0.48f)
                lineToRelative(-0.48f, -3.5f)
                arcToRelative(1.23f, 1.23f, 0f, false, false, -1.7f, -0.98f)
                lineToRelative(-3.27f, 1.33f)
                lineTo(17f, 1.46f)
                curveToRelative(-0.47f, -0.61f, -1.49f, -0.61f, -1.97f, 0f)
                lineToRelative(-2.16f, 2.78f)
                lineTo(9.6f, 2.92f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.1f, 0.07f)
                curveToRelative(-0.34f, 0.19f, -0.57f, 0.52f, -0.62f, 0.9f)
                lineTo(7.4f, 7.39f)
                lineToRelative(-3.48f, 0.48f)
                arcToRelative(1.23f, 1.23f, 0f, false, false, -0.98f, 1.7f)
                lineToRelative(1.32f, 3.26f)
                lineToRelative(-2.78f, 2.16f)
                arcToRelative(1.27f, 1.27f, 0f, false, false, 0f, 1.98f)
                lineToRelative(2.78f, 2.16f)
                lineToRelative(-1.32f, 3.26f)
                curveToRelative(-0.15f, 0.36f, -0.12f, 0.76f, 0.07f, 1.1f)
                curveToRelative(0.2f, 0.33f, 0.52f, 0.56f, 0.91f, 0.61f)
                lineToRelative(3.48f, 0.48f)
                lineToRelative(0.48f, 3.49f)
                curveToRelative(0.05f, 0.38f, 0.28f, 0.72f, 0.61f, 0.91f)
                curveToRelative(0.35f, 0.2f, 0.75f, 0.23f, 1.1f, 0.08f)
                lineToRelative(3.27f, -1.33f)
                lineToRelative(2.16f, 2.78f)
                close()
                moveTo(16f, 9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _AddStarburst32!!
    }

@Suppress("ObjectPropertyName")
private var _AddStarburst32: ImageVector? = null
