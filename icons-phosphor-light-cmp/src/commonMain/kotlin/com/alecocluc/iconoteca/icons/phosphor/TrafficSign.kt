package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TrafficSign: ImageVector
    get() {
        if (_TrafficSign != null) {
            return _TrafficSign!!
        }
        _TrafficSign = ImageVector.Builder(
            name = "TrafficSign",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(241.74f, 117.71f)
                lineTo(138.29f, 14.26f)
                arcToRelative(14.56f, 14.56f, 0f, false, false, -20.58f, 0f)
                lineTo(14.26f, 117.71f)
                arcToRelative(14.56f, 14.56f, 0f, false, false, 0f, 20.58f)
                lineTo(117.71f, 241.74f)
                horizontalLineToRelative(0f)
                arcToRelative(14.56f, 14.56f, 0f, false, false, 20.58f, 0f)
                lineTo(241.74f, 138.29f)
                arcToRelative(14.56f, 14.56f, 0f, false, false, 0f, -20.58f)
                close()
                moveToRelative(-8.49f, 12.1f)
                lineTo(129.81f, 233.25f)
                arcToRelative(2.56f, 2.56f, 0f, false, true, -3.62f, 0f)
                horizontalLineToRelative(0f)
                lineTo(22.75f, 129.81f)
                arcToRelative(2.56f, 2.56f, 0f, false, true, 0f, -3.62f)
                lineTo(126.19f, 22.75f)
                arcToRelative(2.56f, 2.56f, 0f, false, true, 3.62f, 0f)
                lineTo(233.25f, 126.19f)
                arcToRelative(2.56f, 2.56f, 0f, false, true, 0f, 3.62f)
                close()
                moveToRelative(-61f, -14f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                lineToRelative(-24f, 24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineTo(153.51f, 126f)
                horizontalLineTo(112f)
                arcToRelative(18f, 18f, 0f, false, false, -18f, 18f)
                verticalLineToRelative(8f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineToRelative(-8f)
                arcToRelative(30f, 30f, 0f, false, true, 30f, -30f)
                horizontalLineToRelative(41.51f)
                lineToRelative(-13.75f, -13.76f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                close()
            }
        }.build()
        return _TrafficSign!!
    }

@Suppress("ObjectPropertyName")
private var _TrafficSign: ImageVector? = null
