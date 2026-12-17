package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Prescription: ImageVector
    get() {
        if (_Prescription != null) {
            return _Prescription!!
        }
        _Prescription = ImageVector.Builder(
            name = "Prescription",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180.49f, 188f)
                lineToRelative(23.75f, -23.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                lineTo(172f, 179.51f)
                lineToRelative(-45.58f, -45.57f)
                arcTo(50f, 50f, 0f, false, false, 124f, 34f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(134f)
                horizontalLineToRelative(31.51f)
                lineToRelative(54f, 54f)
                lineToRelative(-23.75f, 23.76f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, 8.48f)
                lineTo(172f, 196.49f)
                lineToRelative(23.76f, 23.75f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                close()
                moveTo(78f, 46f)
                horizontalLineToRelative(46f)
                arcToRelative(38f, 38f, 0f, false, true, 0f, 76f)
                horizontalLineTo(78f)
                close()
            }
        }.build()
        return _Prescription!!
    }

@Suppress("ObjectPropertyName")
private var _Prescription: ImageVector? = null
