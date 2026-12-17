package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlipVertical32: ImageVector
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
                moveTo(27.43f, 2.2f)
                curveToRelative(0.36f, 0.23f, 0.57f, 0.63f, 0.57f, 1.05f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(3.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.51f, -2.4f)
                lineToRelative(23.5f, -10.5f)
                curveToRelative(0.39f, -0.16f, 0.83f, -0.13f, 1.19f, 0.1f)
                close()
                moveTo(9.11f, 12.5f)
                horizontalLineTo(25.5f)
                verticalLineTo(5.18f)
                lineTo(9.11f, 12.5f)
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
