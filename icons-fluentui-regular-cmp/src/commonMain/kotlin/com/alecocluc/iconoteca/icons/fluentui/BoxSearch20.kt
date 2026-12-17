package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BoxSearch20: ImageVector
    get() {
        if (_BoxSearch20 != null) {
            return _BoxSearch20!!
        }
        _BoxSearch20 = ImageVector.Builder(
            name = "BoxSearch20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.7f, 2.48f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 2.6f, 0f)
                lineToRelative(5.76f, 2.3f)
                curveToRelative(0.57f, 0.23f, 0.94f, 0.78f, 0.94f, 1.4f)
                verticalLineToRelative(7.64f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.94f, 1.4f)
                lineToRelative(-5.76f, 2.3f)
                curveToRelative(-0.48f, 0.19f, -0.99f, 0.27f, -1.5f, 0.24f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.24f, -0.32f)
                lineToRelative(-0.06f, -0.06f)
                verticalLineTo(8.84f)
                lineTo(3f, 6.24f)
                verticalLineToRelative(2.79f)
                curveToRelative(-0.35f, 0.04f, -0.68f, 0.11f, -1f, 0.23f)
                verticalLineTo(6.18f)
                curveToRelative(0f, -0.62f, 0.37f, -1.17f, 0.94f, -1.4f)
                lineToRelative(5.76f, -2.3f)
                close()
                moveToRelative(2.23f, 0.93f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.86f, 0f)
                lineToRelative(-1.35f, 0.54f)
                lineToRelative(6.16f, 2.46f)
                lineToRelative(2.27f, -0.91f)
                lineToRelative(-5.22f, -2.1f)
                close()
                moveToRelative(1.6f, 3.54f)
                lineTo(6.38f, 4.49f)
                lineToRelative(-2.53f, 1f)
                lineTo(10f, 7.97f)
                lineToRelative(2.53f, -1.01f)
                close()
                moveTo(17f, 6.24f)
                lineToRelative(-6.5f, 2.6f)
                verticalLineToRelative(7.88f)
                curveToRelative(0.15f, -0.03f, 0.29f, -0.07f, 0.43f, -0.13f)
                lineToRelative(5.76f, -2.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.31f, -0.47f)
                verticalLineTo(6.24f)
                close()
                moveTo(3.5f, 17f)
                curveToRelative(0.79f, 0f, 1.51f, -0.26f, 2.1f, -0.7f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(6.3f, 15.6f)
                arcTo(3.5f, 3.5f, 0f, true, false, 3.5f, 17f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
            }
        }.build()
        return _BoxSearch20!!
    }

@Suppress("ObjectPropertyName")
private var _BoxSearch20: ImageVector? = null
