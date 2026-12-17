package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.HandPalm: ImageVector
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
                moveTo(216f, 104f)
                verticalLineToRelative(48f)
                arcToRelative(88f, 88f, 0f, false, true, -176f, 0f)
                verticalLineTo(64f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(32f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                verticalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                verticalLineToRelative(80.67f)
                arcTo(48.08f, 48.08f, 0f, false, false, 128f, 176f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(104f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                close()
            }
        }.build()
        return _HandPalm!!
    }

@Suppress("ObjectPropertyName")
private var _HandPalm: ImageVector? = null
