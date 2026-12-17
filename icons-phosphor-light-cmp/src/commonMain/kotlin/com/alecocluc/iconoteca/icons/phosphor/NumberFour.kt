package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NumberFour: ImageVector
    get() {
        if (_NumberFour != null) {
            return _NumberFour!!
        }
        _NumberFour = ImageVector.Builder(
            name = "NumberFour",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(182f, 152f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(158f)
                verticalLineToRelative(50f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(158f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, true, -5.65f, -8f)
                lineToRelative(40f, -112f)
                arcToRelative(6f, 6f, 0f, false, true, 11.3f, 4f)
                lineTo(80.51f, 146f)
                horizontalLineTo(146f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(50f)
                horizontalLineToRelative(18f)
                arcTo(6f, 6f, 0f, false, true, 182f, 152f)
                close()
            }
        }.build()
        return _NumberFour!!
    }

@Suppress("ObjectPropertyName")
private var _NumberFour: ImageVector? = null
