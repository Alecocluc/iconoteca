package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Pi20: ImageVector
    get() {
        if (_Pi20 != null) {
            return _Pi20!!
        }
        _Pi20 = ImageVector.Builder(
            name = "Pi20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.18f, 4.67f)
                arcToRelative(2f, 2f, 0f, false, false, -0.14f, 1.23f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.98f, 0.2f)
                arcToRelative(3f, 3f, 0f, false, true, 0.23f, -1.9f)
                curveTo(2.66f, 3.5f, 3.38f, 3f, 4.54f, 3f)
                horizontalLineTo(16.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(9.67f)
                curveToRelative(0f, 1.54f, 0.47f, 2.05f, 0.84f, 2.23f)
                curveToRelative(0.42f, 0.2f, 1f, 0.09f, 1.43f, -0.14f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.46f, 0.9f)
                curveToRelative(-0.56f, 0.28f, -1.49f, 0.53f, -2.32f, 0.14f)
                curveToRelative(-0.88f, -0.41f, -1.41f, -1.42f, -1.41f, -3.13f)
                verticalLineTo(4f)
                horizontalLineTo(8f)
                verticalLineToRelative(0.03f)
                arcToRelative(90.2f, 90.2f, 0f, false, true, -0.62f, 6.51f)
                arcToRelative(44.43f, 44.43f, 0f, false, true, -0.6f, 3.52f)
                curveToRelative(-0.23f, 1.06f, -0.5f, 2f, -0.83f, 2.66f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.9f, -0.44f)
                curveToRelative(0.27f, -0.55f, 0.53f, -1.39f, 0.76f, -2.43f)
                curveToRelative(0.22f, -1.03f, 0.42f, -2.22f, 0.58f, -3.44f)
                curveToRelative(0.33f, -2.42f, 0.53f, -4.92f, 0.6f, -6.41f)
                horizontalLineTo(4.55f)
                curveToRelative(-0.83f, 0f, -1.18f, 0.33f, -1.36f, 0.67f)
                close()
            }
        }.build()
        return _Pi20!!
    }

@Suppress("ObjectPropertyName")
private var _Pi20: ImageVector? = null
