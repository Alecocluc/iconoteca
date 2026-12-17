package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NumberFour: ImageVector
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
                moveTo(188f, 152f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(164f)
                verticalLineToRelative(44f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(164f)
                horizontalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, true, -11.3f, -16f)
                lineToRelative(40f, -112f)
                arcTo(12f, 12f, 0f, true, true, 123.3f, 44f)
                lineTo(89f, 140f)
                horizontalLineToRelative(51f)
                verticalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(44f)
                horizontalLineToRelative(12f)
                arcTo(12f, 12f, 0f, false, true, 188f, 152f)
                close()
            }
        }.build()
        return _NumberFour!!
    }

@Suppress("ObjectPropertyName")
private var _NumberFour: ImageVector? = null
