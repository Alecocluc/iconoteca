package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Bank: ImageVector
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
                moveTo(24f, 108f)
                horizontalLineTo(44f)
                verticalLineToRelative(48f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(212f)
                verticalLineTo(108f)
                horizontalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 6.29f, -22.22f)
                lineToRelative(-104f, -64f)
                arcToRelative(12f, 12f, 0f, false, false, -12.58f, 0f)
                lineToRelative(-104f, 64f)
                arcTo(12f, 12f, 0f, false, false, 24f, 108f)
                close()
                moveToRelative(44f, 0f)
                horizontalLineTo(92f)
                verticalLineToRelative(48f)
                horizontalLineTo(68f)
                close()
                moveToRelative(72f, 0f)
                verticalLineToRelative(48f)
                horizontalLineTo(116f)
                verticalLineTo(108f)
                close()
                moveToRelative(48f, 48f)
                horizontalLineTo(164f)
                verticalLineTo(108f)
                horizontalLineToRelative(24f)
                close()
                moveTo(128f, 46.09f)
                lineTo(189.6f, 84f)
                horizontalLineTo(66.4f)
                close()
                moveTo(252f, 208f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(16f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(240f)
                arcTo(12f, 12f, 0f, false, true, 252f, 208f)
                close()
            }
        }.build()
        return _Bank!!
    }

@Suppress("ObjectPropertyName")
private var _Bank: ImageVector? = null
