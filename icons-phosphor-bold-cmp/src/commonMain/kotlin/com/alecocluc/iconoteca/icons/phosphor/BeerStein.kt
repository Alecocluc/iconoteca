package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.BeerStein: ImageVector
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
                moveTo(216f, 84f)
                horizontalLineTo(204f)
                verticalLineTo(72f)
                arcToRelative(44.05f, 44.05f, 0f, false, false, -44f, -44f)
                horizontalLineToRelative(-9.73f)
                curveTo(137.77f, 17.78f, 121.18f, 12f, 104f, 12f)
                curveTo(66.5f, 12f, 36f, 38.92f, 36f, 72f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(184f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(12f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, -28f)
                verticalLineTo(112f)
                arcTo(28f, 28f, 0f, false, false, 216f, 84f)
                close()
                moveTo(104f, 36f)
                curveToRelative(12.85f, 0f, 25f, 4.62f, 33.44f, 12.67f)
                arcToRelative(12f, 12f, 0f, false, false, 8.3f, 3.33f)
                horizontalLineTo(160f)
                arcToRelative(20f, 20f, 0f, false, true, 19.6f, 16f)
                horizontalLineTo(60.28f)
                curveTo(62.72f, 50f, 81.39f, 36f, 104f, 36f)
                close()
                moveToRelative(76f, 168f)
                horizontalLineTo(60f)
                verticalLineTo(92f)
                horizontalLineTo(180f)
                close()
                moveToRelative(40f, -28f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(204f)
                verticalLineTo(108f)
                horizontalLineToRelative(12f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(108f, 120f)
                verticalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(120f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveToRelative(48f, 0f)
                verticalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(120f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _BeerStein!!
    }

@Suppress("ObjectPropertyName")
private var _BeerStein: ImageVector? = null
