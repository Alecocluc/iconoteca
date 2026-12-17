package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.HandPalm: ImageVector
    get() {
        if (_HandPalm != null) {
            return _HandPalm!!
        }
        _HandPalm = ImageVector.Builder(
            name = "HandPalm",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(188f, 92f)
                arcToRelative(23.9f, 23.9f, 0f, false, false, -16f, 6.13f)
                verticalLineTo(60f)
                arcToRelative(24f, 24f, 0f, false, false, -40.07f, -17.8f)
                arcTo(24f, 24f, 0f, false, false, 84f, 44f)
                verticalLineTo(58.13f)
                arcTo(24f, 24f, 0f, false, false, 44f, 76f)
                verticalLineToRelative(76f)
                arcToRelative(84f, 84f, 0f, false, false, 168f, 0f)
                verticalLineTo(116f)
                arcTo(24f, 24f, 0f, false, false, 188f, 92f)
                close()
                moveToRelative(16f, 60f)
                arcToRelative(76f, 76f, 0f, false, true, -152f, 0f)
                verticalLineTo(76f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                verticalLineToRelative(44f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(44f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                verticalLineToRelative(68f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(60f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                verticalLineToRelative(72.18f)
                arcTo(44.06f, 44.06f, 0f, false, false, 124f, 176f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                arcToRelative(36f, 36f, 0f, false, true, 36f, -36f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(116f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                close()
            }
        }.build()
        return _HandPalm!!
    }

@Suppress("ObjectPropertyName")
private var _HandPalm: ImageVector? = null
