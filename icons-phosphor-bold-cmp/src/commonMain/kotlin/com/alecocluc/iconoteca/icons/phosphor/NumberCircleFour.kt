package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NumberCircleFour: ImageVector
    get() {
        if (_NumberCircleFour != null) {
            return _NumberCircleFour!!
        }
        _NumberCircleFour = ImageVector.Builder(
            name = "NumberCircleFour",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(84f, 84f, 0f, true, true, 84f, -84f)
                arcTo(84.09f, 84.09f, 0f, false, true, 128f, 212f)
                close()
                moveToRelative(44f, -68f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(156f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, -11.32f, -16f)
                lineToRelative(24f, -68f)
                arcToRelative(12f, 12f, 0f, true, true, 22.64f, 8f)
                lineTo(113f, 132f)
                horizontalLineToRelative(19f)
                verticalLineTo(116f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(4f)
                arcTo(12f, 12f, 0f, false, true, 172f, 144f)
                close()
            }
        }.build()
        return _NumberCircleFour!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircleFour: ImageVector? = null
