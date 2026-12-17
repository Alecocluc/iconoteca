package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ColorLine20: ImageVector
    get() {
        if (_ColorLine20 != null) {
            return _ColorLine20!!
        }
        _ColorLine20 = ImageVector.Builder(
            name = "ColorLine20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.1f, 12f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-5.3f)
                lineToRelative(-0.57f, 0.57f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.57f, 0.43f)
                horizontalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(0.08f)
                arcTo(1.48f, 1.48f, 0f, false, true, 4f, 12.4f)
                verticalLineToRelative(-0.04f)
                lineToRelative(0.04f, -0.17f)
                lineToRelative(0.05f, -0.2f)
                close()
                moveToRelative(8.07f, -9.38f)
                arcToRelative(2.26f, 2.26f, 0f, false, true, 3.07f, -0.13f)
                lineToRelative(0.13f, 0.12f)
                lineToRelative(0.13f, 0.14f)
                curveToRelative(0.72f, 0.85f, 0.72f, 2.1f, 0f, 2.95f)
                lineToRelative(-0.12f, 0.13f)
                lineToRelative(-5.96f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.55f, 0.34f)
                lineToRelative(-0.16f, 0.05f)
                lineToRelative(-3.08f, 0.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.62f, -0.53f)
                lineToRelative(0.01f, -0.08f)
                lineToRelative(0.8f, -3.07f)
                curveToRelative(0.05f, -0.2f, 0.15f, -0.4f, 0.28f, -0.57f)
                lineToRelative(0.1f, -0.11f)
                lineToRelative(5.97f, -6f)
                close()
                moveToRelative(2.5f, 0.7f)
                arcToRelative(1.26f, 1.26f, 0f, false, false, -1.69f, -0.09f)
                lineToRelative(-0.1f, 0.1f)
                lineToRelative(-5.97f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.1f, 0.14f)
                lineToRelative(-0.03f, 0.08f)
                lineToRelative(-0.58f, 2.26f)
                lineToRelative(2.27f, -0.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.12f, -0.04f)
                lineToRelative(0.05f, -0.03f)
                lineToRelative(0.07f, -0.06f)
                lineToRelative(5.96f, -6f)
                curveToRelative(0.5f, -0.49f, 0.5f, -1.3f, 0f, -1.8f)
                close()
            }
        }.build()
        return _ColorLine20!!
    }

@Suppress("ObjectPropertyName")
private var _ColorLine20: ImageVector? = null
