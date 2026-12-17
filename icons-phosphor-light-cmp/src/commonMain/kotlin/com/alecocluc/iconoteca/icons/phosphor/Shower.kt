package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Shower: ImageVector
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
            ) {
                moveTo(62f, 236f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 62f, 236f)
                close()
                moveToRelative(22f, -42f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 84f, 194f)
                close()
                moveToRelative(-64f, 0f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 20f, 194f)
                close()
                moveToRelative(32f, -32f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 52f, 162f)
                close()
                moveTo(254f, 40f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(219.31f)
                arcToRelative(2f, 2f, 0f, false, false, -1.41f, 0.59f)
                lineToRelative(-28.31f, 28.3f)
                lineTo(167.83f, 202.32f)
                arcToRelative(14f, 14f, 0f, false, true, -23.71f, 7.57f)
                lineToRelative(-98f, -98f)
                arcToRelative(14f, 14f, 0f, false, true, 7.6f, -23.71f)
                lineToRelative(127.4f, -21.76f)
                lineToRelative(28.3f, -28.31f)
                arcToRelative(13.94f, 13.94f, 0f, false, true, 9.9f, -4.1f)
                horizontalLineTo(248f)
                arcTo(6f, 6f, 0f, false, true, 254f, 40f)
                close()
                moveTo(176.66f, 79.34f)
                lineTo(55.7f, 100f)
                arcToRelative(2f, 2f, 0f, false, false, -1.11f, 3.39f)
                lineToRelative(98f, 98f)
                arcToRelative(2f, 2f, 0f, false, false, 3.39f, -1.09f)
                close()
            }
        }.build()
        return _Shower!!
    }

@Suppress("ObjectPropertyName")
private var _Shower: ImageVector? = null
