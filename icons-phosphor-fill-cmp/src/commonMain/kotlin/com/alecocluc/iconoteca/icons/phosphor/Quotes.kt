package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Quotes: ImageVector
    get() {
        if (_Quotes != null) {
            return _Quotes!!
        }
        _Quotes = ImageVector.Builder(
            name = "Quotes",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(116f, 72f)
                verticalLineToRelative(88f)
                arcToRelative(48.05f, 48.05f, 0f, false, true, -48f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                arcToRelative(32f, 32f, 0f, false, false, 32f, -32f)
                verticalLineToRelative(-8f)
                horizontalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(72f)
                arcTo(16f, 16f, 0f, false, true, 40f, 56f)
                horizontalLineToRelative(60f)
                arcTo(16f, 16f, 0f, false, true, 116f, 72f)
                close()
                moveTo(216f, 56f)
                horizontalLineTo(156f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(60f)
                verticalLineToRelative(8f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                arcToRelative(48.05f, 48.05f, 0f, false, false, 48f, -48f)
                verticalLineTo(72f)
                arcTo(16f, 16f, 0f, false, false, 216f, 56f)
                close()
            }
        }.build()
        return _Quotes!!
    }

@Suppress("ObjectPropertyName")
private var _Quotes: ImageVector? = null
