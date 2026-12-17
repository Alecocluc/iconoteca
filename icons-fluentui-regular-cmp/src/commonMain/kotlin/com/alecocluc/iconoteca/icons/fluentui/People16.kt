package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.People16: ImageVector
    get() {
        if (_People16 != null) {
            return _People16!!
        }
        _People16 = ImageVector.Builder(
            name = "People16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 9f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                curveToRelative(0f, 0.97f, -0.6f, 1.73f, -1.41f, 2.23f)
                curveToRelative(-0.82f, 0.5f, -1.91f, 0.77f, -3.09f, 0.77f)
                arcToRelative(6.02f, 6.02f, 0f, false, true, -3.09f, -0.77f)
                curveTo(1.1f, 12.73f, 0.5f, 11.97f, 0.5f, 11f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(-5f, 1f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                curveToRelative(0f, 0.5f, 0.3f, 1f, 0.93f, 1.38f)
                curveToRelative(0.63f, 0.38f, 1.54f, 0.62f, 2.57f, 0.62f)
                curveToRelative(1.03f, 0f, 1.94f, -0.24f, 2.57f, -0.63f)
                curveToRelative(0.63f, -0.38f, 0.93f, -0.86f, 0.93f, -1.37f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(11.65f, -1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.35f, 1.5f)
                curveToRelative(0f, 0.77f, -0.47f, 1.4f, -1.1f, 1.83f)
                curveToRelative(-0.64f, 0.42f, -1.49f, 0.67f, -2.4f, 0.67f)
                arcToRelative(4.6f, 4.6f, 0f, false, true, -1.92f, -0.4f)
                curveToRelative(0.16f, -0.29f, 0.28f, -0.6f, 0.35f, -0.95f)
                curveToRelative(0.43f, 0.21f, 0.97f, 0.35f, 1.57f, 0.35f)
                curveToRelative(0.74f, 0f, 1.4f, -0.2f, 1.84f, -0.5f)
                curveToRelative(0.46f, -0.3f, 0.66f, -0.67f, 0.66f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.4f, -0.49f)
                lineTo(14f, 10f)
                horizontalLineToRelative(-3.67f)
                arcToRelative(3f, 3f, 0f, false, false, -0.58f, -0.98f)
                lineTo(10f, 9f)
                horizontalLineToRelative(4.15f)
                close()
                moveToRelative(-1.92f, -5.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 2.02f, 2.25f)
                verticalLineToRelative(0.23f)
                arcTo(2.25f, 2.25f, 0f, false, true, 12f, 8f)
                lineTo(11.77f, 8f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -2f, -2.01f)
                lineToRelative(-0.02f, -0.23f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(0.23f)
                close()
                moveTo(5f, 2.5f)
                arcTo(2.75f, 2.75f, 0f, true, true, 5f, 8f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
                moveToRelative(7f, 2f)
                arcTo(1.25f, 1.25f, 0f, true, false, 12f, 7f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
                moveToRelative(-7f, -1f)
                arcTo(1.75f, 1.75f, 0f, true, false, 5f, 7f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, -3.5f)
                close()
            }
        }.build()
        return _People16!!
    }

@Suppress("ObjectPropertyName")
private var _People16: ImageVector? = null
