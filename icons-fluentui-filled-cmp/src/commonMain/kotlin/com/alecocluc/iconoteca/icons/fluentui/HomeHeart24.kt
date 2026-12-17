package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HomeHeart24: ImageVector
    get() {
        if (_HomeHeart24 != null) {
            return _HomeHeart24!!
        }
        _HomeHeart24 = ImageVector.Builder(
            name = "HomeHeart24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.45f, 2.53f)
                curveToRelative(-0.84f, -0.7f, -2.06f, -0.7f, -2.9f, 0f)
                lineTo(3.8f, 8.23f)
                curveToRelative(-0.5f, 0.43f, -0.8f, 1.05f, -0.8f, 1.72f)
                verticalLineToRelative(9.3f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(8.62f)
                lineToRelative(-2.07f, -2.13f)
                arcToRelative(4.71f, 4.71f, 0f, false, true, -0.66f, -5.62f)
                arcTo(4.4f, 4.4f, 0f, false, true, 17f, 11.79f)
                arcToRelative(4.4f, 4.4f, 0f, false, true, 4f, -0.53f)
                verticalLineTo(9.95f)
                curveToRelative(0f, -0.67f, -0.3f, -1.3f, -0.8f, -1.72f)
                lineToRelative(-6.75f, -5.7f)
                close()
                moveToRelative(8.53f, 15.64f)
                arcToRelative(3.7f, 3.7f, 0f, false, false, -0.48f, -5.52f)
                arcToRelative(3.4f, 3.4f, 0f, false, false, -4.46f, 0.4f)
                horizontalLineToRelative(-0.08f)
                arcToRelative(3.4f, 3.4f, 0f, false, false, -5.46f, 0.7f)
                arcToRelative(3.71f, 3.71f, 0f, false, false, 0.52f, 4.42f)
                lineToRelative(4.45f, 4.6f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(4.45f, -4.6f)
                close()
            }
        }.build()
        return _HomeHeart24!!
    }

@Suppress("ObjectPropertyName")
private var _HomeHeart24: ImageVector? = null
