package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HomeHeart32: ImageVector
    get() {
        if (_HomeHeart32 != null) {
            return _HomeHeart32!!
        }
        _HomeHeart32 = ImageVector.Builder(
            name = "HomeHeart32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.1f, 2.78f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -4.2f, 0f)
                lineToRelative(-9.75f, 8.28f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 13.54f)
                verticalLineTo(26.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 29f)
                horizontalLineToRelative(12.61f)
                lineToRelative(-3.99f, -4.3f)
                arcToRelative(6.14f, 6.14f, 0f, false, true, 0.22f, -8.54f)
                arcToRelative(5.83f, 5.83f, 0f, false, true, 8.16f, 0f)
                arcToRelative(5.84f, 5.84f, 0f, false, true, 6.5f, -1.13f)
                verticalLineToRelative(-1.49f)
                curveToRelative(0f, -0.95f, -0.42f, -1.86f, -1.15f, -2.48f)
                lineTo(18.1f, 2.78f)
                close()
                moveToRelative(4.4f, 15.72f)
                lineToRelative(-0.65f, -0.82f)
                arcToRelative(4.34f, 4.34f, 0f, false, false, -6.46f, -0.44f)
                arcToRelative(4.64f, 4.64f, 0f, false, false, -0.17f, 6.45f)
                lineToRelative(6.46f, 6.95f)
                arcToRelative(1.1f, 1.1f, 0f, false, false, 1.63f, 0f)
                lineToRelative(6.46f, -6.95f)
                arcToRelative(4.64f, 4.64f, 0f, false, false, -0.16f, -6.45f)
                arcToRelative(4.34f, 4.34f, 0f, false, false, -6.47f, 0.44f)
                lineToRelative(-0.64f, 0.82f)
                close()
            }
        }.build()
        return _HomeHeart32!!
    }

@Suppress("ObjectPropertyName")
private var _HomeHeart32: ImageVector? = null
