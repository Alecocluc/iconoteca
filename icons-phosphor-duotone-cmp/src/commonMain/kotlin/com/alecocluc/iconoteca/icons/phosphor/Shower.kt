package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Shower: ImageVector
    get() {
        if (_Shower != null) {
            return _Shower!!
        }
        _Shower = ImageVector.Builder(
            name = "Shower",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(184f, 72f)
                lineTo(161.91f, 201.31f)
                arcToRelative(8f, 8f, 0f, false, true, -13.54f, 4.34f)
                lineToRelative(-98f, -98f)
                arcToRelative(8f, 8f, 0f, false, true, 4.34f, -13.54f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 236f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 64f, 236f)
                close()
                moveToRelative(20f, -44f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 84f, 192f)
                close()
                moveToRelative(-64f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 20f, 192f)
                close()
                moveToRelative(32f, -32f)
                arcToRelative(12f, 12f, 0f, true, false, 12f, 12f)
                arcTo(12f, 12f, 0f, false, false, 52f, 160f)
                close()
                moveTo(256f, 40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(219.31f)
                lineTo(191.46f, 75.86f)
                lineTo(169.8f, 202.65f)
                arcToRelative(16f, 16f, 0f, false, true, -27.09f, 8.66f)
                lineToRelative(-98f, -98f)
                arcToRelative(16f, 16f, 0f, false, true, 8.69f, -27.1f)
                lineTo(180.14f, 64.54f)
                lineTo(208f, 36.69f)
                arcTo(15.86f, 15.86f, 0f, false, true, 219.31f, 32f)
                horizontalLineTo(248f)
                arcTo(8f, 8f, 0f, false, true, 256f, 40f)
                close()
                moveTo(174.21f, 81.79f)
                lineTo(56f, 102f)
                lineToRelative(98f, 98f)
                close()
            }
        }.build()
        return _Shower!!
    }

@Suppress("ObjectPropertyName")
private var _Shower: ImageVector? = null
