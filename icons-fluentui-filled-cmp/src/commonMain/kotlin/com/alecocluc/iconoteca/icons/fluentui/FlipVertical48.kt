package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlipVertical48: ImageVector
    get() {
        if (_FlipVertical48 != null) {
            return _FlipVertical48!!
        }
        _FlipVertical48 = ImageVector.Builder(
            name = "FlipVertical48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(39.31f, 4.24f)
                curveToRelative(0.43f, 0.27f, 0.69f, 0.75f, 0.69f, 1.26f)
                verticalLineToRelative(15f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-33f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.62f, -2.87f)
                lineToRelative(33f, -15f)
                curveToRelative(0.46f, -0.2f, 1f, -0.17f, 1.43f, 0.1f)
                close()
                moveTo(12.43f, 19f)
                horizontalLineTo(37f)
                verticalLineTo(7.83f)
                lineTo(12.43f, 19f)
                close()
                moveTo(40f, 43f)
                arcToRelative(1f, 1f, 0f, false, true, -1.43f, 0.9f)
                lineToRelative(-34f, -16f)
                arcTo(1f, 1f, 0f, false, true, 5f, 26f)
                horizontalLineToRelative(34f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(16f)
                close()
            }
        }.build()
        return _FlipVertical48!!
    }

@Suppress("ObjectPropertyName")
private var _FlipVertical48: ImageVector? = null
