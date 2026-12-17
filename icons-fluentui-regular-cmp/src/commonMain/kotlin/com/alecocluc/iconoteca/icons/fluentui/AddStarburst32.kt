package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AddStarburst32: ImageVector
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
                moveTo(16f, 9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
                moveToRelative(-0.99f, 21.52f)
                curveToRelative(0.24f, 0.3f, 0.6f, 0.48f, 0.99f, 0.48f)
                lineToRelative(-0.02f, 0.02f)
                curveToRelative(0.39f, 0f, 0.75f, -0.17f, 0.99f, -0.48f)
                lineToRelative(2.16f, -2.78f)
                lineToRelative(3.26f, 1.33f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.7f, -0.99f)
                lineToRelative(0.48f, -3.49f)
                lineToRelative(3.49f, -0.48f)
                curveToRelative(0.38f, -0.06f, 0.72f, -0.28f, 0.91f, -0.62f)
                curveToRelative(0.2f, -0.33f, 0.23f, -0.73f, 0.08f, -1.09f)
                lineToRelative(-1.33f, -3.26f)
                lineTo(30.5f, 17f)
                arcToRelative(1.27f, 1.27f, 0f, false, false, 0f, -1.98f)
                lineToRelative(-2.78f, -2.16f)
                lineToRelative(1.32f, -3.26f)
                curveToRelative(0.15f, -0.36f, 0.12f, -0.76f, -0.07f, -1.1f)
                arcToRelative(1.23f, 1.23f, 0f, false, false, -0.91f, -0.61f)
                lineToRelative(-3.48f, -0.48f)
                lineToRelative(-0.48f, -3.49f)
                arcToRelative(1.23f, 1.23f, 0f, false, false, -1.7f, -0.98f)
                lineToRelative(-3.26f, 1.32f)
                lineToRelative(-2.16f, -2.78f)
                curveToRelative(-0.47f, -0.61f, -1.49f, -0.61f, -1.97f, 0f)
                lineToRelative(-2.16f, 2.78f)
                lineToRelative(-3.26f, -1.32f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.1f, 0.07f)
                curveToRelative(-0.33f, 0.19f, -0.56f, 0.52f, -0.61f, 0.91f)
                lineTo(7.4f, 7.4f)
                lineToRelative(-3.48f, 0.48f)
                arcToRelative(1.23f, 1.23f, 0f, false, false, -0.98f, 1.7f)
                lineToRelative(1.32f, 3.26f)
                lineTo(1.48f, 15f)
                arcToRelative(1.27f, 1.27f, 0f, false, false, 0f, 1.98f)
                lineToRelative(2.78f, 2.16f)
                lineToRelative(-1.32f, 3.26f)
                curveToRelative(-0.15f, 0.36f, -0.12f, 0.76f, 0.07f, 1.1f)
                curveToRelative(0.19f, 0.33f, 0.52f, 0.56f, 0.91f, 0.61f)
                lineToRelative(3.48f, 0.48f)
                lineToRelative(0.48f, 3.49f)
                curveToRelative(0.05f, 0.38f, 0.28f, 0.72f, 0.61f, 0.91f)
                curveToRelative(0.34f, 0.2f, 0.74f, 0.23f, 1.1f, 0.08f)
                lineToRelative(3.26f, -1.33f)
                lineToRelative(2.16f, 2.78f)
                close()
                moveToRelative(-0.58f, -4.01f)
                curveToRelative(-0.38f, -0.5f, -0.98f, -0.77f, -1.58f, -0.77f)
                verticalLineToRelative(0.01f)
                curveToRelative(-0.25f, 0f, -0.51f, 0.05f, -0.75f, 0.15f)
                lineToRelative(-2.37f, 0.96f)
                lineToRelative(-0.35f, -2.53f)
                arcToRelative(2f, 2f, 0f, false, false, -1.71f, -1.71f)
                lineToRelative(-2.53f, -0.35f)
                lineToRelative(0.96f, -2.37f)
                arcToRelative(2f, 2f, 0f, false, false, -0.62f, -2.33f)
                lineTo(3.46f, 16f)
                lineToRelative(2.02f, -1.57f)
                arcToRelative(2f, 2f, 0f, false, false, 0.62f, -2.33f)
                lineToRelative(-0.96f, -2.37f)
                lineToRelative(2.53f, -0.35f)
                arcToRelative(2f, 2f, 0f, false, false, 1.71f, -1.71f)
                lineToRelative(0.35f, -2.53f)
                lineToRelative(2.37f, 0.96f)
                arcToRelative(2f, 2f, 0f, false, false, 2.33f, -0.62f)
                lineTo(16f, 3.46f)
                lineToRelative(1.57f, 2.02f)
                arcToRelative(2f, 2f, 0f, false, false, 2.33f, 0.62f)
                lineToRelative(2.37f, -0.96f)
                lineToRelative(0.35f, 2.53f)
                curveToRelative(0.13f, 0.89f, 0.83f, 1.59f, 1.71f, 1.71f)
                lineToRelative(2.53f, 0.35f)
                lineToRelative(-0.96f, 2.36f)
                arcToRelative(2f, 2f, 0f, false, false, 0.62f, 2.33f)
                lineToRelative(2.02f, 1.57f)
                lineToRelative(-2.02f, 1.57f)
                curveToRelative(-0.7f, 0.55f, -0.95f, 1.5f, -0.62f, 2.33f)
                lineToRelative(0.96f, 2.37f)
                lineToRelative(-2.53f, 0.35f)
                curveToRelative(-0.89f, 0.13f, -1.59f, 0.83f, -1.71f, 1.71f)
                lineToRelative(-0.35f, 2.53f)
                lineToRelative(-2.37f, -0.96f)
                arcToRelative(2f, 2f, 0f, false, false, -2.33f, 0.62f)
                lineTo(16f, 28.53f)
                lineToRelative(-1.57f, -2.02f)
                close()
            }
        }.build()
        return _AddStarburst32!!
    }

@Suppress("ObjectPropertyName")
private var _AddStarburst32: ImageVector? = null
