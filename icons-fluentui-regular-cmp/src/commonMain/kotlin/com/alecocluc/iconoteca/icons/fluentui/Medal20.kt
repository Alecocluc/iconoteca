package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Medal20: ImageVector
    get() {
        if (_Medal20 != null) {
            return _Medal20!!
        }
        _Medal20 = ImageVector.Builder(
            name = "Medal20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.87f, 2f)
                curveToRelative(0.88f, 0f, 1.69f, 0.46f, 2.14f, 1.21f)
                lineToRelative(0.63f, 1.06f)
                curveToRelative(0.24f, 0.39f, 0.36f, 0.83f, 0.36f, 1.28f)
                verticalLineToRelative(0.1f)
                curveToRelative(0f, 0.49f, -0.15f, 0.97f, -0.42f, 1.38f)
                lineToRelative(-3.21f, 4.82f)
                arcToRelative(4f, 4f, 0f, true, true, -6.74f, 0f)
                lineTo(3.42f, 7.03f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 5.64f)
                verticalLineToRelative(-0.09f)
                curveToRelative(0f, -0.45f, 0.12f, -0.9f, 0.36f, -1.28f)
                lineToRelative(0.63f, -1.06f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.13f, 2f)
                horizontalLineToRelative(7.74f)
                close()
                moveTo(10f, 11f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveTo(5f, 3.52f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.15f, 0.2f)
                lineTo(4.2f, 4.79f)
                curveToRelative(-0.14f, 0.24f, -0.21f, 0.5f, -0.21f, 0.77f)
                verticalLineToRelative(0.1f)
                curveToRelative(0f, 0.3f, 0.09f, 0.58f, 0.25f, 0.83f)
                lineToRelative(3.05f, 4.57f)
                curveToRelative(0.5f, -0.47f, 1.13f, -0.8f, 1.83f, -0.95f)
                lineTo(5.25f, 4.27f)
                arcTo(1.46f, 1.46f, 0f, false, true, 5f, 3.52f)
                close()
                moveToRelative(10f, 0f)
                curveToRelative(-0.01f, 0.26f, -0.1f, 0.53f, -0.25f, 0.75f)
                lineToRelative(-3.88f, 5.83f)
                curveToRelative(0.7f, 0.15f, 1.32f, 0.48f, 1.83f, 0.95f)
                lineToRelative(3.05f, -4.57f)
                curveToRelative(0.16f, -0.25f, 0.25f, -0.54f, 0.25f, -0.84f)
                verticalLineToRelative(-0.09f)
                curveToRelative(0f, -0.27f, -0.07f, -0.53f, -0.21f, -0.77f)
                lineToRelative(-0.64f, -1.05f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.15f, -0.21f)
                close()
                moveTo(10f, 9.6f)
                lineTo(12.4f, 6f)
                horizontalLineTo(7.6f)
                lineTo(10f, 9.6f)
                close()
                moveTo(6.46f, 3f)
                arcToRelative(0.46f, 0.46f, 0f, false, false, -0.38f, 0.71f)
                lineToRelative(0.86f, 1.3f)
                lineTo(7f, 5f)
                horizontalLineToRelative(6.06f)
                lineToRelative(0.86f, -1.29f)
                arcToRelative(0.46f, 0.46f, 0f, false, false, -0.38f, -0.71f)
                horizontalLineTo(6.46f)
                close()
            }
        }.build()
        return _Medal20!!
    }

@Suppress("ObjectPropertyName")
private var _Medal20: ImageVector? = null
