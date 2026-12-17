package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Quotes: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(108f, 72f)
                verticalLineToRelative(72f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(60f)
                arcTo(8f, 8f, 0f, false, true, 108f, 72f)
                close()
                moveToRelative(108f, -8f)
                horizontalLineTo(156f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(68f)
                verticalLineTo(72f)
                arcTo(8f, 8f, 0f, false, false, 216f, 64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(100f, 56f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 72f)
                verticalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(60f)
                verticalLineToRelative(8f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                arcToRelative(48.05f, 48.05f, 0f, false, false, 48f, -48f)
                verticalLineTo(72f)
                arcTo(16f, 16f, 0f, false, false, 100f, 56f)
                close()
                moveToRelative(0f, 80f)
                horizontalLineTo(40f)
                verticalLineTo(72f)
                horizontalLineToRelative(60f)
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
                moveToRelative(0f, 80f)
                horizontalLineTo(156f)
                verticalLineTo(72f)
                horizontalLineToRelative(60f)
                close()
            }
        }.build()
        return _Quotes!!
    }

@Suppress("ObjectPropertyName")
private var _Quotes: ImageVector? = null
