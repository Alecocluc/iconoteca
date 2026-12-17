package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.GenderNeuter: ImageVector
    get() {
        if (_GenderNeuter != null) {
            return _GenderNeuter!!
        }
        _GenderNeuter = ImageVector.Builder(
            name = "GenderNeuter",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(167.84f, 108.35f)
                arcToRelative(40f, 40f, 0f, true, true, -36.19f, -36.19f)
                arcTo(40f, 40f, 0f, false, true, 167.84f, 108.35f)
                close()
                moveTo(216f, 40f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, true, 56f, 24f)
                horizontalLineTo(200f)
                arcTo(16f, 16f, 0f, false, true, 216f, 40f)
                close()
                moveToRelative(-32f, 72f)
                arcToRelative(56f, 56f, 0f, true, false, -64f, 55.42f)
                verticalLineToRelative(32.31f)
                arcToRelative(8.18f, 8.18f, 0f, false, false, 7.47f, 8.25f)
                arcToRelative(8f, 8f, 0f, false, false, 8.53f, -8f)
                verticalLineTo(167.42f)
                arcTo(56.09f, 56.09f, 0f, false, false, 184f, 112f)
                close()
            }
        }.build()
        return _GenderNeuter!!
    }

@Suppress("ObjectPropertyName")
private var _GenderNeuter: ImageVector? = null
