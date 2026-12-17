package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.BeerStein: ImageVector
    get() {
        if (_BeerStein != null) {
            return _BeerStein!!
        }
        _BeerStein = ImageVector.Builder(
            name = "BeerStein",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 88f)
                horizontalLineTo(200f)
                verticalLineTo(72f)
                arcToRelative(40f, 40f, 0f, false, false, -40f, -40f)
                horizontalLineTo(148.82f)
                curveToRelative(-11.91f, -10.2f, -28f, -16f, -44.82f, -16f)
                curveTo(68.71f, 16f, 40f, 41.12f, 40f, 72f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(184f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(16f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, -24f)
                verticalLineTo(112f)
                arcTo(24f, 24f, 0f, false, false, 216f, 88f)
                close()
                moveTo(104f, 184f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(48f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveTo(57f, 64f)
                curveToRelative(4.46f, -18.24f, 23.85f, -32f, 47f, -32f)
                curveToRelative(13.87f, 0f, 27.06f, 5f, 36.21f, 13.78f)
                arcTo(8f, 8f, 0f, false, false, 145.74f, 48f)
                horizontalLineTo(160f)
                arcToRelative(24f, 24f, 0f, false, true, 22.62f, 16f)
                close()
                moveTo(224f, 176f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(200f)
                verticalLineTo(104f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                close()
            }
        }.build()
        return _BeerStein!!
    }

@Suppress("ObjectPropertyName")
private var _BeerStein: ImageVector? = null
