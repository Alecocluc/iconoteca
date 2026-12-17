package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlipHorizontal32: ImageVector
    get() {
        if (_FlipHorizontal32 != null) {
            return _FlipHorizontal32!!
        }
        _FlipHorizontal32 = ImageVector.Builder(
            name = "FlipHorizontal32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(29.84f, 27.54f)
                arcTo(1f, 1f, 0f, false, true, 29f, 28f)
                horizontalLineTo(18f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.9f, -0.42f)
                lineToRelative(11f, 24f)
                arcToRelative(1f, 1f, 0f, false, true, -0.06f, 0.96f)
                close()
                moveTo(19f, 7.58f)
                verticalLineTo(26f)
                horizontalLineToRelative(8.44f)
                lineTo(19f, 7.58f)
                close()
                moveTo(3f, 28f)
                arcToRelative(1f, 1f, 0f, false, true, -0.9f, -1.42f)
                lineToRelative(11f, -24f)
                arcTo(1f, 1f, 0f, false, true, 15f, 3f)
                verticalLineToRelative(24f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(3f)
                close()
            }
        }.build()
        return _FlipHorizontal32!!
    }

@Suppress("ObjectPropertyName")
private var _FlipHorizontal32: ImageVector? = null
