package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.TrademarkRegistered: ImageVector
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
                moveTo(152f, 112f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(112f)
                verticalLineTo(96f)
                horizontalLineToRelative(24f)
                arcTo(16f, 16f, 0f, false, true, 152f, 112f)
                close()
                moveToRelative(80f, 16f)
                arcTo(104f, 104f, 0f, true, true, 128f, 24f)
                arcTo(104.11f, 104.11f, 0f, false, true, 232f, 128f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(88f, 88f, 0f, true, false, -88f, 88f)
                arcTo(88.1f, 88.1f, 0f, false, false, 216f, 128f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(72f, 72f, 0f, true, true, -72f, -72f)
                arcTo(72.08f, 72.08f, 0f, false, true, 200f, 128f)
                close()
                moveToRelative(-33.34f, 35.56f)
                lineToRelative(-15.57f, -23.35f)
                arcTo(32f, 32f, 0f, false, false, 136f, 80f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(144f)
                horizontalLineToRelative(22.39f)
                lineToRelative(19f, 28.44f)
                arcToRelative(8f, 8f, 0f, false, false, 13.32f, -8.88f)
                close()
            }
        }.build()
        return _TrademarkRegistered!!
    }

@Suppress("ObjectPropertyName")
private var _TrademarkRegistered: ImageVector? = null
