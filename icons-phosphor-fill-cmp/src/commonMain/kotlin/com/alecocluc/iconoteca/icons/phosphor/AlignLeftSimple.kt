package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.AlignLeftSimple: ImageVector
    get() {
        if (_AlignLeftSimple != null) {
            return _AlignLeftSimple!!
        }
        _AlignLeftSimple = ImageVector.Builder(
            name = "AlignLeftSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 56f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveTo(224f, 80f)
                horizontalLineTo(72f)
                arcTo(16f, 16f, 0f, false, false, 56f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(224f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(96f)
                arcTo(16f, 16f, 0f, false, false, 224f, 80f)
                close()
            }
        }.build()
        return _AlignLeftSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AlignLeftSimple: ImageVector? = null
