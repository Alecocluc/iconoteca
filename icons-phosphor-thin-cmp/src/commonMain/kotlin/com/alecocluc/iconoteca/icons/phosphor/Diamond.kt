package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Diamond: ImageVector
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
                moveTo(232.5f, 119.55f)
                lineTo(136.45f, 23.49f)
                arcToRelative(12f, 12f, 0f, false, false, -16.9f, 0f)
                lineToRelative(-96f, 96.06f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 16.9f)
                lineToRelative(96.05f, 96.06f)
                arcToRelative(12f, 12f, 0f, false, false, 16.9f, 0f)
                lineToRelative(96.05f, -96.06f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -16.9f)
                close()
                moveToRelative(-5.66f, 11.24f)
                lineToRelative(-96.05f, 96.06f)
                arcToRelative(4f, 4f, 0f, false, true, -5.58f, 0f)
                lineToRelative(-96f, -96.06f)
                arcToRelative(3.94f, 3.94f, 0f, false, true, 0f, -5.58f)
                lineToRelative(96.05f, -96.06f)
                arcToRelative(4f, 4f, 0f, false, true, 5.58f, 0f)
                lineToRelative(96.05f, 96.06f)
                arcToRelative(3.94f, 3.94f, 0f, false, true, 0f, 5.58f)
                close()
            }
        }.build()
        return _Diamond!!
    }

@Suppress("ObjectPropertyName")
private var _Diamond: ImageVector? = null
