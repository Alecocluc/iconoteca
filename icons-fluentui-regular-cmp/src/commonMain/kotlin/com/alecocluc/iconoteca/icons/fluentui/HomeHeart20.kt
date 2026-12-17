package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HomeHeart20: ImageVector
    get() {
        if (_HomeHeart20 != null) {
            return _HomeHeart20!!
        }
        _HomeHeart20 = ImageVector.Builder(
            name = "HomeHeart20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 2.39f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2f, 0f)
                lineToRelative(5.5f, 4.94f)
                curveToRelative(0.32f, 0.28f, 0.5f, 0.69f, 0.5f, 1.12f)
                verticalLineToRelative(1.6f)
                arcToRelative(3.56f, 3.56f, 0f, false, false, -1f, -0.02f)
                verticalLineTo(8.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.17f, -0.38f)
                lineToRelative(-5.5f, -4.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.66f, 0f)
                lineToRelative(-5.5f, 4.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.17f, 0.38f)
                verticalLineToRelative(7.05f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(5.43f)
                lineToRelative(0.11f, 0.11f)
                lineToRelative(0.88f, 0.89f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 15.5f)
                verticalLineTo(8.45f)
                curveToRelative(0f, -0.43f, 0.18f, -0.84f, 0.5f, -1.12f)
                lineTo(9f, 2.39f)
                close()
                moveToRelative(9.25f, 9.37f)
                arcToRelative(2.55f, 2.55f, 0f, false, false, -3.63f, 0f)
                lineToRelative(-0.12f, 0.12f)
                lineToRelative(-0.12f, -0.12f)
                arcToRelative(2.55f, 2.55f, 0f, false, false, -3.84f, 0.24f)
                arcToRelative(2.6f, 2.6f, 0f, false, false, 0.21f, 3.41f)
                lineToRelative(3.43f, 3.46f)
                curveToRelative(0.18f, 0.17f, 0.46f, 0.17f, 0.64f, 0f)
                lineToRelative(3.43f, -3.46f)
                curveToRelative(1f, -1f, 1f, -2.64f, 0f, -3.65f)
                close()
            }
        }.build()
        return _HomeHeart20!!
    }

@Suppress("ObjectPropertyName")
private var _HomeHeart20: ImageVector? = null
