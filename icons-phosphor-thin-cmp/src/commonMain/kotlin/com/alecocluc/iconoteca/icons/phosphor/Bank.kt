package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Bank: ImageVector
    get() {
        if (_Bank != null) {
            return _Bank!!
        }
        _Bank = ImageVector.Builder(
            name = "Bank",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 100f)
                horizontalLineTo(52f)
                verticalLineToRelative(72f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(204f)
                verticalLineTo(100f)
                horizontalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, false, 2.1f, -7.41f)
                lineToRelative(-104f, -64f)
                arcToRelative(4f, 4f, 0f, false, false, -4.2f, 0f)
                lineToRelative(-104f, 64f)
                arcTo(4f, 4f, 0f, false, false, 24f, 100f)
                close()
                moveToRelative(36f, 0f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(72f)
                horizontalLineTo(60f)
                close()
                moveToRelative(88f, 0f)
                verticalLineToRelative(72f)
                horizontalLineTo(108f)
                verticalLineTo(100f)
                close()
                moveToRelative(48f, 72f)
                horizontalLineTo(156f)
                verticalLineTo(100f)
                horizontalLineToRelative(40f)
                close()
                moveTo(128f, 36.7f)
                lineTo(217.87f, 92f)
                horizontalLineTo(38.13f)
                close()
                moveTo(244f, 208f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(240f)
                arcTo(4f, 4f, 0f, false, true, 244f, 208f)
                close()
            }
        }.build()
        return _Bank!!
    }

@Suppress("ObjectPropertyName")
private var _Bank: ImageVector? = null
