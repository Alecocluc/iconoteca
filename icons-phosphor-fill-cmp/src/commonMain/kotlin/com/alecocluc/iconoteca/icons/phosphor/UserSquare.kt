package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.UserSquare: ImageVector
    get() {
        if (_UserSquare != null) {
            return _UserSquare!!
        }
        _UserSquare = ImageVector.Builder(
            name = "UserSquare",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(172f, 120f)
                arcToRelative(44f, 44f, 0f, true, true, -44f, -44f)
                arcTo(44f, 44f, 0f, false, true, 172f, 120f)
                close()
                moveToRelative(52f, -72f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, true, 48f, 32f)
                horizontalLineTo(208f)
                arcTo(16f, 16f, 0f, false, true, 224f, 48f)
                close()
                moveTo(208f, 208f)
                verticalLineTo(48f)
                horizontalLineTo(48f)
                verticalLineTo(208f)
                horizontalLineToRelative(3.67f)
                arcToRelative(80.58f, 80.58f, 0f, false, true, 26.07f, -38.25f)
                quadToRelative(3.08f, -2.48f, 6.36f, -4.62f)
                arcToRelative(4f, 4f, 0f, false, true, 4.81f, 0.33f)
                arcToRelative(59.82f, 59.82f, 0f, false, false, 78.18f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 4.81f, -0.33f)
                quadToRelative(3.28f, 2.15f, 6.36f, 4.62f)
                arcTo(80.58f, 80.58f, 0f, false, true, 204.33f, 208f)
                horizontalLineTo(208f)
                close()
            }
        }.build()
        return _UserSquare!!
    }

@Suppress("ObjectPropertyName")
private var _UserSquare: ImageVector? = null
