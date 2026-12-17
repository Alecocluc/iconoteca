package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TextT: ImageVector
    get() {
        if (_TextT != null) {
            return _TextT!!
        }
        _TextT = ImageVector.Builder(
            name = "TextT",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 56f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(68f)
                horizontalLineTo(140f)
                verticalLineTo(188f)
                horizontalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(20f)
                verticalLineTo(68f)
                horizontalLineTo(68f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, true, 56f, 44f)
                horizontalLineTo(200f)
                arcTo(12f, 12f, 0f, false, true, 212f, 56f)
                close()
            }
        }.build()
        return _TextT!!
    }

@Suppress("ObjectPropertyName")
private var _TextT: ImageVector? = null
