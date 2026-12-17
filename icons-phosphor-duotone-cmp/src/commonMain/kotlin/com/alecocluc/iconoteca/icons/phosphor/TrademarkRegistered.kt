package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.TrademarkRegistered: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                arcToRelative(96f, 96f, 0f, true, true, -96f, -96f)
                arcTo(96f, 96f, 0f, false, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(88f, 88f, 0f, true, true, 88f, -88f)
                arcTo(88.1f, 88.1f, 0f, false, true, 128f, 216f)
                close()
                moveToRelative(23.09f, -75.79f)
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
                moveTo(112f, 96f)
                horizontalLineToRelative(24f)
                arcToRelative(16f, 16f, 0f, false, true, 0f, 32f)
                horizontalLineTo(112f)
                close()
            }
        }.build()
        return _TrademarkRegistered!!
    }

@Suppress("ObjectPropertyName")
private var _TrademarkRegistered: ImageVector? = null
