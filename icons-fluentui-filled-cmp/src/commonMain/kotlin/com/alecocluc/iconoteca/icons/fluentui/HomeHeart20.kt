package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HomeHeart20: ImageVector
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
                moveTo(11f, 2.39f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2f, 0f)
                lineTo(3.5f, 7.33f)
                curveToRelative(-0.32f, 0.28f, -0.5f, 0.69f, -0.5f, 1.12f)
                verticalLineToRelative(7.05f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(6.42f)
                lineToRelative(-0.88f, -0.89f)
                arcToRelative(3.6f, 3.6f, 0f, false, true, 0f, -5.06f)
                arcToRelative(3.55f, 3.55f, 0f, false, true, 4.46f, -0.48f)
                arcToRelative(3.54f, 3.54f, 0f, false, true, 2.5f, -0.53f)
                verticalLineToRelative(-1.6f)
                curveToRelative(0f, -0.42f, -0.18f, -0.83f, -0.5f, -1.11f)
                lineTo(11f, 2.39f)
                close()
                moveToRelative(7.25f, 9.37f)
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
