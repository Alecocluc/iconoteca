package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Hash: ImageVector
    get() {
        if (_Hash != null) {
            return _Hash!!
        }
        _Hash = ImageVector.Builder(
            name = "Hash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 84f)
                horizontalLineTo(180.2f)
                lineToRelative(7.61f, -41.85f)
                arcToRelative(12f, 12f, 0f, false, false, -23.62f, -4.3f)
                lineTo(155.8f, 84f)
                horizontalLineTo(116.2f)
                lineToRelative(7.61f, -41.85f)
                arcToRelative(12f, 12f, 0f, true, false, -23.62f, -4.3f)
                lineTo(91.8f, 84f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(87.44f)
                lineToRelative(-7.27f, 40f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(75.8f)
                lineToRelative(-7.61f, 41.85f)
                arcToRelative(12f, 12f, 0f, false, false, 9.66f, 14f)
                arcTo(11.43f, 11.43f, 0f, false, false, 80f, 228f)
                arcToRelative(12f, 12f, 0f, false, false, 11.8f, -9.86f)
                lineTo(100.2f, 172f)
                horizontalLineToRelative(39.6f)
                lineToRelative(-7.61f, 41.85f)
                arcToRelative(12f, 12f, 0f, false, false, 9.66f, 14f)
                arcToRelative(11.43f, 11.43f, 0f, false, false, 2.16f, 0.2f)
                arcToRelative(12f, 12f, 0f, false, false, 11.8f, -9.86f)
                lineTo(164.2f, 172f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(168.56f)
                lineToRelative(7.27f, -40f)
                horizontalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(-79.83f, 64f)
                horizontalLineTo(104.56f)
                lineToRelative(7.27f, -40f)
                horizontalLineToRelative(39.61f)
                close()
            }
        }.build()
        return _Hash!!
    }

@Suppress("ObjectPropertyName")
private var _Hash: ImageVector? = null
