package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Sunglasses: ImageVector
    get() {
        if (_Sunglasses != null) {
            return _Sunglasses!!
        }
        _Sunglasses = ImageVector.Builder(
            name = "Sunglasses",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 36f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineToRelative(52f)
                horizontalLineTo(44f)
                verticalLineTo(72f)
                arcTo(12f, 12f, 0f, false, true, 56f, 60f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                arcTo(36f, 36f, 0f, false, false, 20f, 72f)
                verticalLineToRelative(92f)
                arcToRelative(48f, 48f, 0f, false, false, 96f, 0f)
                verticalLineTo(148f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(16f)
                arcToRelative(48f, 48f, 0f, false, false, 96f, 0f)
                verticalLineTo(72f)
                arcTo(36f, 36f, 0f, false, false, 200f, 36f)
                close()
                moveToRelative(11.18f, 134.21f)
                lineTo(189f, 148f)
                horizontalLineToRelative(23f)
                verticalLineToRelative(16f)
                arcTo(24f, 24f, 0f, false, true, 211.18f, 170.21f)
                close()
                moveTo(44f, 164f)
                verticalLineToRelative(-7f)
                lineToRelative(30.21f, 30.21f)
                arcTo(24f, 24f, 0f, false, true, 44f, 164f)
                close()
                moveToRelative(48f, 0f)
                arcToRelative(24f, 24f, 0f, false, true, -0.82f, 6.21f)
                lineTo(69f, 148f)
                horizontalLineTo(92f)
                close()
                moveToRelative(72f, 0f)
                verticalLineToRelative(-7f)
                lineToRelative(30.21f, 30.21f)
                arcTo(24f, 24f, 0f, false, true, 164f, 164f)
                close()
            }
        }.build()
        return _Sunglasses!!
    }

@Suppress("ObjectPropertyName")
private var _Sunglasses: ImageVector? = null
