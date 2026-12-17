package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.BeerStein: ImageVector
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
                moveTo(216f, 92f)
                horizontalLineTo(196f)
                verticalLineTo(72f)
                arcToRelative(36f, 36f, 0f, false, false, -36f, -36f)
                horizontalLineTo(147.31f)
                curveTo(136f, 25.81f, 120.34f, 20f, 104f, 20f)
                curveTo(70.92f, 20f, 44f, 43.33f, 44f, 72f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(196f)
                horizontalLineToRelative(20f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(112f)
                arcTo(20f, 20f, 0f, false, false, 216f, 92f)
                close()
                moveTo(104f, 28f)
                curveToRelative(14.89f, 0f, 29.09f, 5.43f, 39f, 14.89f)
                arcTo(4f, 4f, 0f, false, false, 145.74f, 44f)
                horizontalLineTo(160f)
                arcToRelative(28f, 28f, 0f, false, true, 27.71f, 24f)
                horizontalLineTo(52.22f)
                curveTo(54.62f, 45.61f, 76.92f, 28f, 104f, 28f)
                close()
                moveToRelative(84f, 180f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(76f)
                horizontalLineTo(188f)
                close()
                moveToRelative(40f, -32f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(196f)
                verticalLineTo(100f)
                horizontalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                close()
                moveTo(100f, 104f)
                verticalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(48f, 0f)
                verticalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
        }.build()
        return _BeerStein!!
    }

@Suppress("ObjectPropertyName")
private var _BeerStein: ImageVector? = null
