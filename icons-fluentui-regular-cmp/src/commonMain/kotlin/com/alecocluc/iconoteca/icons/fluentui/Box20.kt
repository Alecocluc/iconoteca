package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Box20: ImageVector
    get() {
        if (_Box20 != null) {
            return _Box20!!
        }
        _Box20 = ImageVector.Builder(
            name = "Box20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.3f, 2.48f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -2.6f, 0f)
                lineToRelative(-5.76f, 2.3f)
                arcTo(1.5f, 1.5f, 0f, false, false, 2f, 6.18f)
                verticalLineToRelative(7.64f)
                curveToRelative(0f, 0.62f, 0.37f, 1.17f, 0.94f, 1.4f)
                lineToRelative(5.76f, 2.3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 2.6f, 0f)
                lineToRelative(5.76f, -2.3f)
                curveToRelative(0.57f, -0.23f, 0.94f, -0.78f, 0.94f, -1.4f)
                verticalLineTo(6.18f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.94f, -1.4f)
                lineToRelative(-5.76f, -2.3f)
                close()
                moveToRelative(-2.23f, 0.93f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.86f, 0f)
                lineToRelative(5.22f, 2.09f)
                lineToRelative(-2.27f, 0.91f)
                lineToRelative(-6.16f, -2.46f)
                lineToRelative(1.35f, -0.54f)
                close()
                moveToRelative(-2.7f, 1.08f)
                lineToRelative(6.16f, 2.46f)
                lineTo(10f, 7.96f)
                lineTo(3.85f, 5.5f)
                lineToRelative(2.53f, -1.01f)
                close()
                moveToRelative(4.13f, 4.35f)
                lineToRelative(6.5f, -2.6f)
                verticalLineToRelative(7.58f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.31f, 0.47f)
                lineToRelative(-5.76f, 2.3f)
                curveToRelative(-0.14f, 0.06f, -0.28f, 0.1f, -0.43f, 0.13f)
                verticalLineTo(8.84f)
                close()
                moveToRelative(-1f, 0f)
                verticalLineToRelative(7.88f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.43f, -0.13f)
                lineToRelative(-5.76f, -2.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.31f, -0.47f)
                verticalLineTo(6.24f)
                lineToRelative(6.5f, 2.6f)
                close()
            }
        }.build()
        return _Box20!!
    }

@Suppress("ObjectPropertyName")
private var _Box20: ImageVector? = null
