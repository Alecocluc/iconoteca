package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Outline._4Square: ImageVector
    get() {
        if (__4Square != null) {
            return __4Square!!
        }
        __4Square = ImageVector.Builder(
            name = "_4Square",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.519f, 5.057f)
                quadToRelative(0.33f, -0.527f, 0.657f, -1.055f)
                horizontalLineToRelative(1.933f)
                verticalLineToRelative(5.332f)
                horizontalLineToRelative(1.008f)
                verticalLineToRelative(1.107f)
                horizontalLineTo(10.11f)
                verticalLineTo(12f)
                horizontalLineTo(8.85f)
                verticalLineToRelative(-1.559f)
                horizontalLineTo(4.978f)
                verticalLineTo(9.322f)
                curveToRelative(0.77f, -1.427f, 1.656f, -2.847f, 2.542f, -4.265f)
                close()
                moveTo(6.225f, 9.281f)
                verticalLineToRelative(0.053f)
                horizontalLineTo(8.85f)
                verticalLineTo(5.063f)
                horizontalLineToRelative(-0.065f)
                curveToRelative(-0.867f, 1.33f, -1.787f, 2.806f, -2.56f, 4.218f)
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 2f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(12f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(2f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
                moveToRelative(15f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                close()
            }
        }.build()
        return __4Square!!
    }

@Suppress("ObjectPropertyName")
private var __4Square: ImageVector? = null
