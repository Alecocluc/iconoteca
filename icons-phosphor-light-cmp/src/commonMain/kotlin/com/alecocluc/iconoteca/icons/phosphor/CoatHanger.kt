package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CoatHanger: ImageVector
    get() {
        if (_CoatHanger != null) {
            return _CoatHanger!!
        }
        _CoatHanger = ImageVector.Builder(
            name = "CoatHanger",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240.37f, 172.8f)
                lineTo(138f, 96f)
                lineToRelative(25.59f, -19.2f)
                arcTo(6f, 6f, 0f, false, false, 166f, 72f)
                arcToRelative(38f, 38f, 0f, true, false, -76f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                arcToRelative(26f, 26f, 0f, false, true, 51.82f, -2.88f)
                lineToRelative(-29.32f, 22f)
                lineToRelative(-0.21f, 0.16f)
                lineTo(15.63f, 172.8f)
                arcTo(14f, 14f, 0f, false, false, 24f, 198f)
                horizontalLineTo(232f)
                arcToRelative(14f, 14f, 0f, false, false, 8.39f, -25.2f)
                close()
                moveToRelative(-6.5f, 11.83f)
                arcTo(1.85f, 1.85f, 0f, false, true, 232f, 186f)
                horizontalLineTo(24f)
                arcToRelative(2f, 2f, 0f, false, true, -1.19f, -3.6f)
                lineTo(128f, 103.5f)
                lineToRelative(105.17f, 78.9f)
                arcTo(1.85f, 1.85f, 0f, false, true, 233.87f, 184.63f)
                close()
            }
        }.build()
        return _CoatHanger!!
    }

@Suppress("ObjectPropertyName")
private var _CoatHanger: ImageVector? = null
