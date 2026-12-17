package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ShieldCheckered: ImageVector
    get() {
        if (_ShieldCheckered != null) {
            return _ShieldCheckered!!
        }
        _ShieldCheckered = ImageVector.Builder(
            name = "ShieldCheckered",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 44f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 56f)
                verticalLineToRelative(58.77f)
                curveToRelative(0f, 86.87f, 73.54f, 115.7f, 88.28f, 120.59f)
                arcToRelative(11.68f, 11.68f, 0f, false, false, 3.7f, 0.62f)
                horizontalLineToRelative(0f)
                arcToRelative(11.68f, 11.68f, 0f, false, false, 3.7f, -0.62f)
                curveTo(146.46f, 230.49f, 220f, 201.66f, 220f, 114.79f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 208f, 44f)
                close()
                moveToRelative(4f, 12f)
                verticalLineToRelative(58.77f)
                curveToRelative(0f, 3.16f, -0.12f, 6.22f, -0.31f, 9.21f)
                horizontalLineTo(132f)
                verticalLineTo(52f)
                horizontalLineToRelative(76f)
                arcTo(4f, 4f, 0f, false, true, 212f, 56f)
                close()
                moveTo(44f, 56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(76f)
                verticalLineToRelative(72f)
                horizontalLineTo(44.31f)
                curveToRelative(-0.19f, -3f, -0.31f, -6f, -0.31f, -9.21f)
                close()
                moveToRelative(1.09f, 76f)
                horizontalLineTo(124f)
                verticalLineToRelative(94.81f)
                curveTo(107f, 220.55f, 53.4f, 196f, 45.09f, 132f)
                close()
                moveTo(132f, 226.81f)
                verticalLineTo(132f)
                horizontalLineToRelative(78.91f)
                curveTo(202.6f, 196f, 149f, 220.55f, 132f, 226.81f)
                close()
            }
        }.build()
        return _ShieldCheckered!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldCheckered: ImageVector? = null
