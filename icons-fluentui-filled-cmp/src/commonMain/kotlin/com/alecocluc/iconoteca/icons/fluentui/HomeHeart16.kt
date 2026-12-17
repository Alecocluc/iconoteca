package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HomeHeart16: ImageVector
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
                moveTo(7.31f, 1.26f)
                arcToRelative(1f, 1f, 0f, false, true, 1.38f, 0f)
                lineToRelative(4.84f, 4.58f)
                curveToRelative(0.14f, 0.13f, 0.25f, 0.29f, 0.33f, 0.46f)
                arcToRelative(3.54f, 3.54f, 0f, false, false, -3.36f, 0.27f)
                arcToRelative(3.55f, 3.55f, 0f, false, false, -4.46f, 0.48f)
                arcToRelative(3.6f, 3.6f, 0f, false, false, 0f, 5.06f)
                lineTo(7.91f, 14f)
                horizontalLineTo(3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 12.5f)
                verticalLineTo(6.93f)
                curveToRelative(0f, -0.41f, 0.17f, -0.8f, 0.47f, -1.09f)
                lineTo(7.3f, 1.26f)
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
