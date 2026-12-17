package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Guest20: ImageVector
    get() {
        if (_Guest20 != null) {
            return _Guest20!!
        }
        _Guest20 = ImageVector.Builder(
            name = "Guest20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 9f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveToRelative(2f, -1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(-3.47f, 5.3f)
                curveToRelative(-0.08f, -0.75f, 0.56f, -1.3f, 1.22f, -1.3f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.66f, 0f, 1.3f, 0.55f, 1.22f, 1.3f)
                arcToRelative(2.93f, 2.93f, 0f, false, true, -0.79f, 1.8f)
                curveToRelative(-0.55f, 0.57f, -1.41f, 0.9f, -2.68f, 0.9f)
                curveToRelative(-1.27f, 0f, -2.13f, -0.33f, -2.68f, -0.9f)
                arcToRelative(2.93f, 2.93f, 0f, false, true, -0.79f, -1.8f)
                close()
                moveToRelative(1.04f, -0.23f)
                arcToRelative(0.15f, 0.15f, 0f, false, false, -0.04f, 0.13f)
                curveToRelative(0.04f, 0.45f, 0.18f, 0.88f, 0.5f, 1.2f)
                curveToRelative(0.3f, 0.32f, 0.88f, 0.6f, 1.97f, 0.6f)
                curveToRelative(1.1f, 0f, 1.66f, -0.28f, 1.98f, -0.6f)
                curveToRelative(0.31f, -0.32f, 0.45f, -0.75f, 0.5f, -1.2f)
                curveToRelative(0f, -0.05f, -0.02f, -0.09f, -0.05f, -0.13f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.18f, -0.07f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.18f, 0.07f)
                close()
                moveTo(8.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(7.5f, -0.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                curveTo(4.67f, 2f, 4f, 2.67f, 4f, 3.5f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-13f)
                close()
                moveTo(5.5f, 3f)
                horizontalLineToRelative(9f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-13f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _Guest20!!
    }

@Suppress("ObjectPropertyName")
private var _Guest20: ImageVector? = null
