package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pi20: ImageVector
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
                moveTo(3.4f, 4.78f)
                curveToRelative(-0.17f, 0.32f, -0.18f, 0.76f, -0.12f, 1.07f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.47f, 0.3f)
                curveToRelative(-0.1f, -0.52f, -0.11f, -1.34f, 0.26f, -2.06f)
                curveToRelative(0.41f, -0.79f, 1.22f, -1.34f, 2.47f, -1.34f)
                horizontalLineTo(16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.25f)
                verticalLineToRelative(9.42f)
                curveToRelative(0f, 1.5f, 0.45f, 1.89f, 0.7f, 2f)
                curveToRelative(0.32f, 0.15f, 0.8f, 0.08f, 1.21f, -0.13f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.68f, 1.34f)
                curveToRelative(-0.6f, 0.3f, -1.6f, 0.58f, -2.53f, 0.15f)
                curveToRelative(-1.01f, -0.47f, -1.56f, -1.61f, -1.56f, -3.36f)
                verticalLineTo(4.25f)
                horizontalLineTo(8.24f)
                arcToRelative(90.75f, 90.75f, 0f, false, true, -0.6f, 6.32f)
                arcToRelative(44.66f, 44.66f, 0f, false, true, -0.61f, 3.55f)
                arcToRelative(12.38f, 12.38f, 0f, false, true, -0.86f, 2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.34f, -0.68f)
                curveToRelative(0.26f, -0.5f, 0.5f, -1.33f, 0.73f, -2.36f)
                curveToRelative(0.23f, -1.03f, 0.42f, -2.21f, 0.58f, -3.42f)
                curveToRelative(0.31f, -2.28f, 0.5f, -4.62f, 0.6f, -6.13f)
                horizontalLineToRelative(-2.2f)
                curveToRelative(-0.74f, 0f, -1.01f, 0.28f, -1.14f, 0.53f)
                close()
            }
        }.build()
        return _Pi20!!
    }

@Suppress("ObjectPropertyName")
private var _Pi20: ImageVector? = null
