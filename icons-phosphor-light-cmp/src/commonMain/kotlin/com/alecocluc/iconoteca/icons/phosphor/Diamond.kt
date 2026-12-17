package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Diamond: ImageVector
    get() {
        if (_Diamond != null) {
            return _Diamond!!
        }
        _Diamond = ImageVector.Builder(
            name = "Diamond",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(233.92f, 118.14f)
                lineTo(137.86f, 22.08f)
                arcToRelative(14f, 14f, 0f, false, false, -19.72f, 0f)
                lineTo(22.08f, 118.14f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, 19.72f)
                lineToRelative(96.06f, 96.06f)
                horizontalLineToRelative(0f)
                arcToRelative(14f, 14f, 0f, false, false, 19.72f, 0f)
                lineToRelative(96f, -96.06f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, 0f, -19.72f)
                close()
                moveToRelative(-8.49f, 11.24f)
                lineToRelative(-96.05f, 96.06f)
                arcToRelative(2f, 2f, 0f, false, true, -2.76f, 0f)
                lineTo(30.57f, 129.38f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.76f)
                lineToRelative(96.05f, -96.06f)
                arcToRelative(2f, 2f, 0f, false, true, 2.76f, 0f)
                lineToRelative(96.05f, 96.06f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 2.76f)
                close()
            }
        }.build()
        return _Diamond!!
    }

@Suppress("ObjectPropertyName")
private var _Diamond: ImageVector? = null
