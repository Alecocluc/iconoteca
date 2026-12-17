package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlipHorizontal48: ImageVector
    get() {
        if (_FlipHorizontal48 != null) {
            return _FlipHorizontal48!!
        }
        _FlipHorizontal48 = ImageVector.Builder(
            name = "FlipHorizontal48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(43.76f, 39.31f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.26f, 0.69f)
                horizontalLineToRelative(-15f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-33f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.87f, -0.62f)
                lineToRelative(15f, 33f)
                curveToRelative(0.2f, 0.46f, 0.17f, 1f, -0.1f, 1.43f)
                close()
                moveTo(29f, 12.43f)
                verticalLineTo(37f)
                horizontalLineToRelative(11.17f)
                lineTo(29f, 12.43f)
                close()
                moveTo(5f, 40f)
                arcToRelative(1f, 1f, 0f, false, true, -0.9f, -1.43f)
                lineToRelative(16f, -34f)
                arcTo(1f, 1f, 0f, false, true, 22f, 5f)
                verticalLineToRelative(34f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _FlipHorizontal48!!
    }

@Suppress("ObjectPropertyName")
private var _FlipHorizontal48: ImageVector? = null
