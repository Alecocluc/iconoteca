package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Box20: ImageVector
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
                moveToRelative(10f, 7.96f)
                lineToRelative(3.03f, -1.21f)
                lineToRelative(-7.5f, -3f)
                lineToRelative(-2.59f, 1.03f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.36f, 0.21f)
                lineTo(10f, 7.96f)
                close()
                moveToRelative(-7.96f, -2.1f)
                curveToRelative(-0.03f, 0.1f, -0.04f, 0.2f, -0.04f, 0.32f)
                verticalLineToRelative(7.64f)
                curveToRelative(0f, 0.62f, 0.37f, 1.17f, 0.94f, 1.4f)
                lineToRelative(5.76f, 2.3f)
                curveToRelative(0.26f, 0.1f, 0.53f, 0.17f, 0.8f, 0.21f)
                verticalLineToRelative(-8.9f)
                lineTo(2.04f, 5.86f)
                close()
                moveToRelative(8.46f, 11.87f)
                curveToRelative(0.27f, -0.04f, 0.54f, -0.1f, 0.8f, -0.21f)
                lineToRelative(5.76f, -2.3f)
                curveToRelative(0.57f, -0.23f, 0.94f, -0.78f, 0.94f, -1.4f)
                verticalLineTo(6.18f)
                curveToRelative(0f, -0.11f, -0.01f, -0.22f, -0.04f, -0.33f)
                lineTo(10.5f, 8.84f)
                verticalLineToRelative(8.9f)
                close()
                moveTo(17.42f, 5f)
                lineToRelative(-3.04f, 1.22f)
                lineToRelative(-7.5f, -3f)
                lineToRelative(1.82f, -0.73f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 2.6f, 0f)
                lineToRelative(5.76f, 2.3f)
                curveToRelative(0.13f, 0.06f, 0.25f, 0.13f, 0.36f, 0.21f)
                close()
            }
        }.build()
        return _Box20!!
    }

@Suppress("ObjectPropertyName")
private var _Box20: ImageVector? = null
