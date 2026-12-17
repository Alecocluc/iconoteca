package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Lightning: ImageVector
    get() {
        if (_Lightning != null) {
            return _Lightning!!
        }
        _Lightning = ImageVector.Builder(
            name = "Lightning",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(219.68f, 117.26f)
                arcToRelative(12f, 12f, 0f, false, false, -7.47f, -8.5f)
                lineTo(157.77f, 88.35f)
                lineToRelative(14f, -70f)
                arcTo(12f, 12f, 0f, false, false, 151.23f, 7.81f)
                lineToRelative(-112f, 120f)
                arcToRelative(12f, 12f, 0f, false, false, 4.56f, 19.43f)
                lineToRelative(54.44f, 20.41f)
                lineToRelative(-14f, 70f)
                arcToRelative(12f, 12f, 0f, false, false, 20.54f, 10.54f)
                lineToRelative(112f, -120f)
                arcTo(12f, 12f, 0f, false, false, 219.68f, 117.26f)
                close()
                moveTo(116.05f, 200.93f)
                lineToRelative(7.72f, -38.58f)
                arcToRelative(12f, 12f, 0f, false, false, -7.56f, -13.59f)
                lineTo(69f, 131.07f)
                lineToRelative(70.93f, -76f)
                lineToRelative(-7.72f, 38.58f)
                arcToRelative(12f, 12f, 0f, false, false, 7.56f, 13.59f)
                lineTo(187f, 124.93f)
                close()
            }
        }.build()
        return _Lightning!!
    }

@Suppress("ObjectPropertyName")
private var _Lightning: ImageVector? = null
