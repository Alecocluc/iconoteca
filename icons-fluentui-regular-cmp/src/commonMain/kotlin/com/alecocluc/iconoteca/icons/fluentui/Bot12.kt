package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Bot12: ImageVector
    get() {
        if (_Bot12 != null) {
            return _Bot12!!
        }
        _Bot12 = ImageVector.Builder(
            name = "Bot12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 6f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                curveToRelative(0f, 1.12f, -0.46f, 2.01f, -1.21f, 2.62f)
                curveToRelative(-0.74f, 0.59f, -1.74f, 0.88f, -2.79f, 0.88f)
                arcToRelative(4.43f, 4.43f, 0f, false, true, -2.79f, -0.88f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 7.5f)
                curveToRelative(0f, -0.78f, 0.59f, -1.42f, 1.35f, -1.5f)
                horizontalLineTo(8.5f)
                close()
                moveToRelative(-5f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                curveToRelative(0f, 0.82f, 0.32f, 1.42f, 0.84f, 1.83f)
                curveToRelative(0.52f, 0.43f, 1.28f, 0.67f, 2.16f, 0.67f)
                curveToRelative(0.88f, 0f, 1.64f, -0.24f, 2.16f, -0.67f)
                curveToRelative(0.52f, -0.4f, 0.84f, -1.01f, 0.84f, -1.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(6f, 0f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(1f)
                horizontalLineToRelative(1f)
                curveTo(8.33f, 1f, 9f, 1.67f, 9f, 2.5f)
                verticalLineToRelative(1f)
                curveTo(9f, 4.33f, 8.33f, 5f, 7.5f, 5f)
                horizontalLineToRelative(-3f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 3.5f)
                verticalLineToRelative(-1f)
                curveTo(3f, 1.67f, 3.67f, 1f, 4.5f, 1f)
                horizontalLineToRelative(1f)
                verticalLineTo(0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(4.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _Bot12!!
    }

@Suppress("ObjectPropertyName")
private var _Bot12: ImageVector? = null
