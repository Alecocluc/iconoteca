package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TrademarkRegistered: ImageVector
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
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(92f, 92f, 0f, true, true, 92f, -92f)
                arcTo(92.1f, 92.1f, 0f, false, true, 128f, 220f)
                close()
                moveToRelative(17.12f, -81.53f)
                arcTo(28f, 28f, 0f, false, false, 136f, 84f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(140f)
                horizontalLineToRelative(28.52f)
                lineToRelative(20.15f, 30.23f)
                arcToRelative(4f, 4f, 0f, false, false, 6.66f, -4.44f)
                close()
                moveTo(108f, 92f)
                horizontalLineToRelative(28f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, 40f)
                horizontalLineTo(108f)
                close()
            }
        }.build()
        return _TrademarkRegistered!!
    }

@Suppress("ObjectPropertyName")
private var _TrademarkRegistered: ImageVector? = null
