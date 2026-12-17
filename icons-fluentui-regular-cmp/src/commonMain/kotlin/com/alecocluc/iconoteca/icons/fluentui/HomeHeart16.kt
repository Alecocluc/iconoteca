package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HomeHeart16: ImageVector
    get() {
        if (_HomeHeart16 != null) {
            return _HomeHeart16!!
        }
        _HomeHeart16 = ImageVector.Builder(
            name = "HomeHeart16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.69f, 1.26f)
                arcToRelative(1f, 1f, 0f, false, false, -1.38f, 0f)
                lineTo(2.47f, 5.84f)
                curveToRelative(-0.3f, 0.28f, -0.47f, 0.68f, -0.47f, 1.1f)
                verticalLineToRelative(5.56f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(4.41f)
                lineToRelative(-0.99f, -1f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(6.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.16f, -0.36f)
                lineTo(8f, 1.99f)
                lineTo(12.25f, 6f)
                arcToRelative(3.56f, 3.56f, 0f, false, true, 1.61f, 0.29f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.33f, -0.46f)
                lineTo(8.7f, 1.26f)
                close()
                moveTo(14f, 7.54f)
                arcToRelative(2.54f, 2.54f, 0f, false, false, -3.38f, 0.22f)
                lineToRelative(-0.12f, 0.12f)
                lineToRelative(-0.12f, -0.12f)
                arcToRelative(2.55f, 2.55f, 0f, false, false, -3.63f, 0f)
                curveToRelative(-1f, 1f, -1f, 2.64f, 0f, 3.65f)
                lineToRelative(3.43f, 3.46f)
                curveToRelative(0.18f, 0.17f, 0.46f, 0.17f, 0.64f, 0f)
                lineToRelative(3.43f, -3.46f)
                arcTo(2.6f, 2.6f, 0f, false, false, 14f, 7.54f)
                close()
            }
        }.build()
        return _HomeHeart16!!
    }

@Suppress("ObjectPropertyName")
private var _HomeHeart16: ImageVector? = null
