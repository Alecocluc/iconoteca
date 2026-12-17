package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.NumberFive: ImageVector
    get() {
        if (_NumberFive != null) {
            return _NumberFive!!
        }
        _NumberFive = ImageVector.Builder(
            name = "NumberFive",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 24f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 40f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 200f, 24f)
                close()
                moveToRelative(-76f, 80f)
                arcToRelative(44f, 44f, 0f, true, true, -34.22f, 71.66f)
                arcToRelative(8f, 8f, 0f, false, true, 12.44f, -10.06f)
                arcToRelative(28f, 28f, 0f, true, false, 0.35f, -35.62f)
                arcToRelative(8f, 8f, 0f, false, true, -14f, -6.29f)
                lineToRelative(7.55f, -52.82f)
                arcTo(8f, 8f, 0f, false, true, 104f, 64f)
                horizontalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(110.94f)
                lineTo(107f, 107.4f)
                arcTo(44f, 44f, 0f, false, true, 124f, 104f)
                close()
            }
        }.build()
        return _NumberFive!!
    }

@Suppress("ObjectPropertyName")
private var _NumberFive: ImageVector? = null
