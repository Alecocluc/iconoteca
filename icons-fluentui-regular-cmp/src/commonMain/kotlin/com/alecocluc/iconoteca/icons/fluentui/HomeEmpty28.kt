package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HomeEmpty28: ImageVector
    get() {
        if (_HomeEmpty28 != null) {
            return _HomeEmpty28!!
        }
        _HomeEmpty28 = ImageVector.Builder(
            name = "HomeEmpty28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.6f, 3.5f)
                curveToRelative(0.81f, -0.66f, 1.99f, -0.66f, 2.8f, 0f)
                lineToRelative(7.76f, 6.21f)
                curveToRelative(0.53f, 0.43f, 0.84f, 1.08f, 0.84f, 1.76f)
                verticalLineToRelative(11.28f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 25f, 4f, 24f, 4f, 22.75f)
                verticalLineTo(11.47f)
                curveToRelative(0f, -0.68f, 0.31f, -1.33f, 0.84f, -1.76f)
                lineTo(12.6f, 3.5f)
                close()
                moveToRelative(9.15f, 20f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(11.47f)
                curveToRelative(0f, -0.23f, -0.1f, -0.44f, -0.28f, -0.59f)
                lineToRelative(-7.75f, -6.21f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.94f, 0f)
                lineToRelative(-7.75f, 6.21f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.28f, 0.59f)
                verticalLineToRelative(11.28f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(15.5f)
                close()
            }
        }.build()
        return _HomeEmpty28!!
    }

@Suppress("ObjectPropertyName")
private var _HomeEmpty28: ImageVector? = null
