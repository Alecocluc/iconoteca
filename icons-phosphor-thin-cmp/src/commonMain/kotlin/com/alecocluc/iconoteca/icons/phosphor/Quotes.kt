package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Quotes: ImageVector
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
                moveTo(100f, 60f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 72f)
                verticalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(64f)
                verticalLineToRelative(12f)
                arcToRelative(36f, 36f, 0f, false, true, -36f, 36f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                arcToRelative(44.05f, 44.05f, 0f, false, false, 44f, -44f)
                verticalLineTo(72f)
                arcTo(12f, 12f, 0f, false, false, 100f, 60f)
                close()
                moveToRelative(4f, 80f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(60f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(216f, 60f)
                horizontalLineTo(156f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(64f)
                verticalLineToRelative(12f)
                arcToRelative(36f, 36f, 0f, false, true, -36f, 36f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                arcToRelative(44.05f, 44.05f, 0f, false, false, 44f, -44f)
                verticalLineTo(72f)
                arcTo(12f, 12f, 0f, false, false, 216f, 60f)
                close()
                moveToRelative(4f, 80f)
                horizontalLineTo(156f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(60f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
            }
        }.build()
        return _Quotes!!
    }

@Suppress("ObjectPropertyName")
private var _Quotes: ImageVector? = null
