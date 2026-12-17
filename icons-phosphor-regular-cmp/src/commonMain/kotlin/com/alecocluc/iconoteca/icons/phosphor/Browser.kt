package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Browser: ImageVector
    get() {
        if (_Browser != null) {
            return _Browser!!
        }
        _Browser = ImageVector.Builder(
            name = "Browser",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 40f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 56f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 216f, 40f)
                close()
                moveToRelative(0f, 16f)
                verticalLineTo(88f)
                horizontalLineTo(40f)
                verticalLineTo(56f)
                close()
                moveToRelative(0f, 144f)
                horizontalLineTo(40f)
                verticalLineTo(104f)
                horizontalLineTo(216f)
                verticalLineToRelative(96f)
                close()
            }
        }.build()
        return _Browser!!
    }

@Suppress("ObjectPropertyName")
private var _Browser: ImageVector? = null
