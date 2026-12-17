package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HomeHeart24: ImageVector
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
                moveTo(10.55f, 2.53f)
                curveToRelative(0.84f, -0.7f, 2.06f, -0.7f, 2.9f, 0f)
                lineToRelative(6.75f, 5.7f)
                curveToRelative(0.5f, 0.42f, 0.8f, 1.05f, 0.8f, 1.71f)
                verticalLineToRelative(1.32f)
                arcToRelative(4.4f, 4.4f, 0f, false, false, -1.5f, -0.26f)
                verticalLineTo(9.94f)
                curveToRelative(0f, -0.22f, -0.1f, -0.43f, -0.27f, -0.57f)
                lineToRelative(-6.75f, -5.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.96f, 0f)
                lineToRelative(-6.75f, 5.7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.27f, 0.57f)
                verticalLineToRelative(9.31f)
                curveToRelative(0f, 0.14f, 0.11f, 0.25f, 0.25f, 0.25f)
                horizontalLineToRelative(7.17f)
                lineToRelative(1.45f, 1.5f)
                horizontalLineTo(4.75f)
                curveTo(3.78f, 21f, 3f, 20.22f, 3f, 19.25f)
                verticalLineToRelative(-9.3f)
                curveToRelative(0f, -0.67f, 0.3f, -1.3f, 0.8f, -1.73f)
                lineToRelative(6.75f, -5.69f)
                close()
                moveToRelative(11.43f, 15.64f)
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
