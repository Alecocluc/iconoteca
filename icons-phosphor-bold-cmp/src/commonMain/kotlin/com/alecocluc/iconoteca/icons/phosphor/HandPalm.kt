package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.HandPalm: ImageVector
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
                moveTo(188f, 84f)
                arcToRelative(32f, 32f, 0f, false, false, -8f, 1f)
                verticalLineTo(60f)
                arcToRelative(32f, 32f, 0f, false, false, -43.21f, -30f)
                arcTo(32f, 32f, 0f, false, false, 76f, 44f)
                verticalLineToRelative(1f)
                arcTo(32f, 32f, 0f, false, false, 36f, 76f)
                verticalLineToRelative(76f)
                arcToRelative(92f, 92f, 0f, false, false, 184f, 0f)
                verticalLineTo(116f)
                arcTo(32f, 32f, 0f, false, false, 188f, 84f)
                close()
                moveToRelative(8f, 68f)
                arcToRelative(68f, 68f, 0f, false, true, -136f, 0f)
                verticalLineTo(76f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(44f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(44f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(68f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(60f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(65.4f)
                arcTo(52.09f, 52.09f, 0f, false, false, 116f, 176f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                arcToRelative(28f, 28f, 0f, false, true, 28f, -28f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(116f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _HandPalm!!
    }

@Suppress("ObjectPropertyName")
private var _HandPalm: ImageVector? = null
