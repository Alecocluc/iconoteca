package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BeerStein: ImageVector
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
                moveTo(216f, 90f)
                horizontalLineTo(198f)
                verticalLineTo(72f)
                arcToRelative(38f, 38f, 0f, false, false, -38f, -38f)
                horizontalLineTo(148.07f)
                curveTo(136.47f, 23.8f, 120.56f, 18f, 104f, 18f)
                curveTo(69.81f, 18f, 42f, 42.22f, 42f, 72f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(184f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(198f)
                horizontalLineToRelative(18f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, -22f)
                verticalLineTo(112f)
                arcTo(22f, 22f, 0f, false, false, 216f, 90f)
                close()
                moveTo(104f, 30f)
                curveToRelative(14.38f, 0f, 28.08f, 5.22f, 37.59f, 14.33f)
                arcTo(6f, 6f, 0f, false, false, 145.74f, 46f)
                horizontalLineTo(160f)
                arcToRelative(26f, 26f, 0f, false, true, 25.29f, 20f)
                horizontalLineTo(54.52f)
                curveTo(58f, 45.67f, 78.86f, 30f, 104f, 30f)
                close()
                moveToRelative(82f, 178f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(78f)
                horizontalLineTo(186f)
                close()
                moveToRelative(40f, -32f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, 10f)
                horizontalLineTo(198f)
                verticalLineTo(102f)
                horizontalLineToRelative(18f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                close()
                moveTo(102f, 104f)
                verticalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(48f, 0f)
                verticalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
            }
        }.build()
        return _BeerStein!!
    }

@Suppress("ObjectPropertyName")
private var _BeerStein: ImageVector? = null
