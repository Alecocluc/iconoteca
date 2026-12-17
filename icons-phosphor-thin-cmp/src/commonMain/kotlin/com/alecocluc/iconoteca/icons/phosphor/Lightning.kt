package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Lightning: ImageVector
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
                moveTo(211.89f, 119.09f)
                arcToRelative(4f, 4f, 0f, false, false, -2.49f, -2.84f)
                lineToRelative(-60.81f, -22.8f)
                lineToRelative(15.33f, -76.67f)
                arcToRelative(4f, 4f, 0f, false, false, -6.84f, -3.51f)
                lineToRelative(-112f, 120f)
                arcToRelative(4f, 4f, 0f, false, false, -1f, 3.64f)
                arcToRelative(4f, 4f, 0f, false, false, 2.49f, 2.84f)
                lineToRelative(60.81f, 22.8f)
                lineTo(92.08f, 239.22f)
                arcToRelative(4f, 4f, 0f, false, false, 6.84f, 3.51f)
                lineToRelative(112f, -120f)
                arcTo(4f, 4f, 0f, false, false, 211.89f, 119.09f)
                close()
                moveTo(102.68f, 227f)
                lineToRelative(13.24f, -66.2f)
                arcToRelative(4f, 4f, 0f, false, false, -2.52f, -4.53f)
                lineTo(55f, 134.36f)
                lineTo(153.32f, 29f)
                lineToRelative(-13.24f, 66.2f)
                arcToRelative(4f, 4f, 0f, false, false, 2.52f, 4.53f)
                lineTo(201f, 121.64f)
                close()
            }
        }.build()
        return _Lightning!!
    }

@Suppress("ObjectPropertyName")
private var _Lightning: ImageVector? = null
