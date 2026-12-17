package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShieldError32: ImageVector
    get() {
        if (_ShieldError32 != null) {
            return _ShieldError32!!
        }
        _ShieldError32 = ImageVector.Builder(
            name = "ShieldError32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 21.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveTo(16.1f, 8f)
                curveToRelative(0.5f, 0.06f, 0.9f, 0.48f, 0.9f, 1f)
                verticalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-0.1f)
                arcToRelative(1f, 1f, 0f, false, true, -0.9f, -1f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(0.1f)
                close()
                moveToRelative(-0.65f, -5.83f)
                arcToRelative(1f, 1f, 0f, false, true, 1.1f, 0f)
                arcTo(25.23f, 25.23f, 0f, false, false, 28.1f, 6.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.9f, 1f)
                verticalLineTo(16f)
                curveToRelative(0f, 3.57f, -1.73f, 6.57f, -4.01f, 8.87f)
                lineToRelative(-0.7f, 0.68f)
                curveToRelative(-2.48f, 2.3f, -5.54f, 3.87f, -7.89f, 4.37f)
                lineToRelative(-0.3f, 0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.2f, 0f)
                lineToRelative(-0.3f, -0.07f)
                curveToRelative(-2.35f, -0.5f, -5.4f, -2.07f, -7.9f, -4.37f)
                lineToRelative(-0.69f, -0.68f)
                curveTo(4.73f, 22.57f, 3f, 19.57f, 3f, 16f)
                verticalLineTo(7.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.9f, -1f)
                curveToRelative(4.78f, -0.47f, 8.63f, -2.39f, 11.55f, -4.33f)
                close()
                moveTo(16f, 4.19f)
                arcTo(27.2f, 27.2f, 0f, false, true, 5f, 8.4f)
                verticalLineTo(16f)
                curveToRelative(0f, 3.12f, 1.71f, 5.92f, 4.06f, 8.08f)
                curveToRelative(2.27f, 2.1f, 5f, 3.47f, 6.94f, 3.88f)
                arcToRelative(16.26f, 16.26f, 0f, false, false, 6.94f, -3.88f)
                curveTo(25.3f, 21.92f, 27f, 19.12f, 27f, 16f)
                verticalLineTo(8.39f)
                arcToRelative(27.2f, 27.2f, 0f, false, true, -11f, -4.2f)
                close()
            }
        }.build()
        return _ShieldError32!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldError32: ImageVector? = null
