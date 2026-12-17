package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BoardGames20: ImageVector
    get() {
        if (_BoardGames20 != null) {
            return _BoardGames20!!
        }
        _BoardGames20 = ImageVector.Builder(
            name = "BoardGames20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.95f, 5.5f)
                arcToRelative(2.6f, 2.6f, 0f, false, true, 0.98f, 0.18f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -2.29f, 4.42f)
                lineToRelative(0.45f, 1.86f)
                curveToRelative(0.2f, 0.78f, -0.4f, 1.54f, -1.21f, 1.54f)
                horizontalLineToRelative(-0.76f)
                curveToRelative(-0.81f, 0f, -1.41f, -0.76f, -1.22f, -1.55f)
                lineToRelative(0.45f, -1.85f)
                arcToRelative(2.48f, 2.48f, 0f, false, true, -1.41f, 0.4f)
                arcToRelative(2f, 2f, 0f, false, false, -0.7f, -1.07f)
                arcToRelative(3.99f, 3.99f, 0f, false, false, -0.4f, -3.64f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.2f, -0.29f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.46f, -3f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.45f, 3f)
                close()
                moveTo(6.5f, 5f)
                arcToRelative(3f, 3f, 0f, false, false, -2.24f, 5f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(0.52f)
                arcToRelative(5.76f, 5.76f, 0f, false, true, -1.9f, 3.3f)
                curveToRelative(-0.35f, 0.28f, -0.62f, 0.73f, -0.62f, 1.25f)
                curveToRelative(0f, 0.8f, 0.65f, 1.45f, 1.45f, 1.45f)
                horizontalLineToRelative(6.1f)
                curveToRelative(0.8f, 0f, 1.45f, -0.65f, 1.45f, -1.45f)
                curveToRelative(0f, -0.52f, -0.27f, -0.97f, -0.62f, -1.26f)
                arcTo(5.76f, 5.76f, 0f, false, true, 8.48f, 12f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-0.26f)
                arcTo(3f, 3f, 0f, false, false, 6.5f, 5f)
                close()
            }
        }.build()
        return _BoardGames20!!
    }

@Suppress("ObjectPropertyName")
private var _BoardGames20: ImageVector? = null
