package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Wallet: ImageVector
    get() {
        if (_Wallet != null) {
            return _Wallet!!
        }
        _Wallet = ImageVector.Builder(
            name = "Wallet",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(196f, 140f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 196f, 140f)
                close()
                moveToRelative(40f, -32f)
                verticalLineToRelative(80f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, 32f)
                horizontalLineTo(60f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, -32f)
                verticalLineTo(68.92f)
                arcTo(32f, 32f, 0f, false, true, 60f, 36f)
                horizontalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(60f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8.26f)
                verticalLineToRelative(0.08f)
                arcTo(8.32f, 8.32f, 0f, false, false, 60.48f, 76f)
                horizontalLineTo(204f)
                arcTo(32f, 32f, 0f, false, true, 236f, 108f)
                close()
                moveToRelative(-24f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(60.48f)
                arcTo(33.72f, 33.72f, 0f, false, true, 52f, 98.92f)
                verticalLineTo(188f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(204f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                close()
            }
        }.build()
        return _Wallet!!
    }

@Suppress("ObjectPropertyName")
private var _Wallet: ImageVector? = null
