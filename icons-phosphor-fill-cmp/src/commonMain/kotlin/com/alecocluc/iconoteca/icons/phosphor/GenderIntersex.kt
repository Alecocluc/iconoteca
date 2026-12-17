package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.GenderIntersex: ImageVector
    get() {
        if (_GenderIntersex != null) {
            return _GenderIntersex!!
        }
        _GenderIntersex = ImageVector.Builder(
            name = "GenderIntersex",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(147.91f, 113.72f)
                arcToRelative(28f, 28f, 0f, true, true, -25.63f, -25.63f)
                arcTo(28f, 28f, 0f, false, true, 147.91f, 113.72f)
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
                moveTo(188f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(152.27f)
                arcTo(8.17f, 8.17f, 0f, false, false, 144f, 55.47f)
                arcTo(8f, 8f, 0f, false, false, 152f, 64f)
                horizontalLineToRelative(8.69f)
                lineTo(144.92f, 79.77f)
                arcTo(44f, 44f, 0f, true, false, 112f, 159.26f)
                verticalLineTo(176f)
                horizontalLineTo(92.27f)
                arcTo(8.17f, 8.17f, 0f, false, false, 84f, 183.47f)
                arcTo(8f, 8f, 0f, false, false, 92f, 192f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(15.73f)
                arcToRelative(8.18f, 8.18f, 0f, false, false, 7.47f, 8.25f)
                arcToRelative(8f, 8f, 0f, false, false, 8.53f, -8f)
                verticalLineTo(192f)
                horizontalLineToRelative(19.73f)
                arcToRelative(8.17f, 8.17f, 0f, false, false, 8.25f, -7.47f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8.53f)
                horizontalLineTo(128f)
                verticalLineTo(159.26f)
                arcToRelative(44f, 44f, 0f, false, false, 28.24f, -68.18f)
                lineTo(172f, 75.31f)
                verticalLineToRelative(8.42f)
                arcTo(8.18f, 8.18f, 0f, false, false, 179.47f, 92f)
                arcTo(8f, 8f, 0f, false, false, 188f, 84f)
                close()
            }
        }.build()
        return _GenderIntersex!!
    }

@Suppress("ObjectPropertyName")
private var _GenderIntersex: ImageVector? = null
