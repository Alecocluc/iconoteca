package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonHeart28: ImageVector
    get() {
        if (_PersonHeart28 != null) {
            return _PersonHeart28!!
        }
        _PersonHeart28 = ImageVector.Builder(
            name = "PersonHeart28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.63f, 16.13f)
                arcToRelative(3.71f, 3.71f, 0f, false, true, 5.33f, 5.17f)
                lineToRelative(-5.24f, 5.4f)
                arcToRelative(1f, 1f, 0f, false, true, -1.44f, 0f)
                lineToRelative(-5.23f, -5.4f)
                arcToRelative(3.71f, 3.71f, 0f, false, true, 5.32f, -5.17f)
                lineToRelative(0.63f, 0.64f)
                lineToRelative(0.63f, -0.64f)
                close()
                moveTo(12.86f, 16f)
                arcToRelative(4.71f, 4.71f, 0f, false, false, 0.47f, 6f)
                lineToRelative(3.64f, 3.74f)
                curveToRelative(-0.93f, 0.17f, -1.92f, 0.26f, -2.97f, 0.26f)
                curveToRelative(-5.79f, 0f, -10f, -2.57f, -10f, -6.29f)
                verticalLineTo(19f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(5.86f)
                close()
                moveTo(14f, 2f)
                arcToRelative(6f, 6f, 0f, true, true, 0f, 12f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                close()
            }
        }.build()
        return _PersonHeart28!!
    }

@Suppress("ObjectPropertyName")
private var _PersonHeart28: ImageVector? = null
