package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BatterySaver20: ImageVector
    get() {
        if (_BatterySaver20 != null) {
            return _BatterySaver20!!
        }
        _BatterySaver20 = ImageVector.Builder(
            name = "BatterySaver20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.18f, 4.27f)
                curveToRelative(0.23f, -0.36f, 0.78f, -0.37f, 0.99f, 0.02f)
                curveTo(6.38f, 6.53f, 7f, 8.33f, 7f, 9.56f)
                curveToRelative(0f, 1.24f, -0.58f, 2.28f, -1.14f, 2.77f)
                arcToRelative(0.93f, 0.93f, 0f, false, true, -0.15f, 0.1f)
                lineToRelative(-0.09f, 0.05f)
                arcToRelative(0.35f, 0.35f, 0f, false, true, -0.5f, -0.39f)
                lineToRelative(0.03f, -0.07f)
                curveToRelative(0.47f, -1.19f, 0.7f, -2.36f, 0.68f, -3.5f)
                arcToRelative(0.59f, 0.59f, 0f, false, false, -0.59f, -0.58f)
                arcToRelative(0.59f, 0.59f, 0f, false, false, -0.57f, 0.56f)
                verticalLineToRelative(0.02f)
                curveToRelative(0f, 0.29f, 0f, 0.58f, -0.04f, 0.88f)
                lineToRelative(-0.05f, 0.37f)
                lineToRelative(-0.04f, 0.19f)
                lineToRelative(-0.05f, 0.26f)
                lineToRelative(-0.08f, 0.32f)
                lineToRelative(-0.03f, 0.12f)
                curveToRelative(-0.13f, 0.48f, -0.31f, 0.96f, -0.53f, 1.44f)
                arcTo(5.55f, 5.55f, 0f, false, true, 0.8f, 14.96f)
                arcToRelative(0.58f, 0.58f, 0f, false, true, -0.77f, -0.32f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, 0.32f, -0.77f)
                arcToRelative(4.69f, 4.69f, 0f, false, false, 1.8f, -1.28f)
                curveTo(0.88f, 12.2f, 0.13f, 11.3f, 0.03f, 10.03f)
                curveTo(-0.1f, 8.6f, 0.43f, 7.64f, 1.78f, 6.56f)
                lineToRelative(0.65f, -0.5f)
                lineToRelative(0.29f, -0.23f)
                arcToRelative(6.9f, 6.9f, 0f, false, false, 1.46f, -1.56f)
                close()
                moveTo(16f, 5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(-1f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(16f)
                close()
            }
        }.build()
        return _BatterySaver20!!
    }

@Suppress("ObjectPropertyName")
private var _BatterySaver20: ImageVector? = null
