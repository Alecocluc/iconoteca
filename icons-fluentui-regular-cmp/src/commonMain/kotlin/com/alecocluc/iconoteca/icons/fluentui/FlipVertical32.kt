package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlipVertical32: ImageVector
    get() {
        if (_FlipVertical32 != null) {
            return _FlipVertical32!!
        }
        _FlipVertical32 = ImageVector.Builder(
            name = "FlipVertical32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(27.54f, 2.16f)
                arcTo(1f, 1f, 0f, false, true, 28f, 3f)
                verticalLineToRelative(11f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.42f, -1.9f)
                lineToRelative(24f, -11f)
                arcToRelative(1f, 1f, 0f, false, true, 0.96f, 0.06f)
                close()
                moveTo(7.58f, 13f)
                horizontalLineTo(26f)
                verticalLineTo(4.56f)
                lineTo(7.58f, 13f)
                close()
                moveTo(28f, 29f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 0.9f)
                lineToRelative(-24f, -11f)
                arcTo(1f, 1f, 0f, false, true, 3f, 17f)
                horizontalLineToRelative(24f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(11f)
                close()
            }
        }.build()
        return _FlipVertical32!!
    }

@Suppress("ObjectPropertyName")
private var _FlipVertical32: ImageVector? = null
