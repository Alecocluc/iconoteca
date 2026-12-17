package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TrademarkRegistered: ImageVector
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
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(90f, 90f, 0f, true, true, 90f, -90f)
                arcTo(90.1f, 90.1f, 0f, false, true, 128f, 218f)
                close()
                moveToRelative(20.16f, -78.58f)
                arcTo(30f, 30f, 0f, false, false, 136f, 82f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(142f)
                horizontalLineToRelative(25.46f)
                lineTo(155f, 171.33f)
                arcToRelative(6f, 6f, 0f, true, false, 10f, -6.66f)
                close()
                moveTo(110f, 94f)
                horizontalLineToRelative(26f)
                arcToRelative(18f, 18f, 0f, false, true, 0f, 36f)
                horizontalLineTo(110f)
                close()
            }
        }.build()
        return _TrademarkRegistered!!
    }

@Suppress("ObjectPropertyName")
private var _TrademarkRegistered: ImageVector? = null
