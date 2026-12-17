package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Quotes: ImageVector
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
                moveTo(100f, 52f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 72f)
                verticalLineToRelative(64f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(96f)
                verticalLineToRelative(4f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, 28f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                arcToRelative(52.06f, 52.06f, 0f, false, false, 52f, -52f)
                verticalLineTo(72f)
                arcTo(20f, 20f, 0f, false, false, 100f, 52f)
                close()
                moveToRelative(-4f, 80f)
                horizontalLineTo(44f)
                verticalLineTo(76f)
                horizontalLineTo(96f)
                close()
                moveTo(216f, 52f)
                horizontalLineTo(156f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(64f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(4f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, 28f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                arcToRelative(52.06f, 52.06f, 0f, false, false, 52f, -52f)
                verticalLineTo(72f)
                arcTo(20f, 20f, 0f, false, false, 216f, 52f)
                close()
                moveToRelative(-4f, 80f)
                horizontalLineTo(160f)
                verticalLineTo(76f)
                horizontalLineToRelative(52f)
                close()
            }
        }.build()
        return _Quotes!!
    }

@Suppress("ObjectPropertyName")
private var _Quotes: ImageVector? = null
