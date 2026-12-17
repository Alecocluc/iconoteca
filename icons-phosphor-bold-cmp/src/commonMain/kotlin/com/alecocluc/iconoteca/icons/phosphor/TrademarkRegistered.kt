package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TrademarkRegistered: ImageVector
    get() {
        if (_TrademarkRegistered != null) {
            return _TrademarkRegistered!!
        }
        _TrademarkRegistered = ImageVector.Builder(
            name = "TrademarkRegistered",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(84f, 84f, 0f, true, true, 84f, -84f)
                arcTo(84.09f, 84.09f, 0f, false, true, 128f, 212f)
                close()
                moveToRelative(28.7f, -70.58f)
                arcTo(36f, 36f, 0f, false, false, 136f, 76f)
                horizontalLineTo(104f)
                arcTo(12f, 12f, 0f, false, false, 92f, 88f)
                verticalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(148f)
                horizontalLineToRelative(16.24f)
                lineTo(150f, 174.66f)
                arcToRelative(12f, 12f, 0f, false, false, 20f, -13.32f)
                close()
                moveTo(116f, 100f)
                horizontalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(116f)
                close()
            }
        }.build()
        return _TrademarkRegistered!!
    }

@Suppress("ObjectPropertyName")
private var _TrademarkRegistered: ImageVector? = null
