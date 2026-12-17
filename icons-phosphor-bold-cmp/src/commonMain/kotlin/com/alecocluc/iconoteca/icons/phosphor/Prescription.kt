package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Prescription: ImageVector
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
                moveTo(189f, 188f)
                lineToRelative(19.52f, -19.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                lineTo(172f, 171f)
                lineTo(138.93f, 138f)
                arcTo(56f, 56f, 0f, false, false, 124f, 28f)
                horizontalLineTo(72f)
                arcTo(12f, 12f, 0f, false, false, 60f, 40f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(140f)
                horizontalLineToRelative(23f)
                lineToRelative(48f, 48f)
                lineToRelative(-19.52f, 19.51f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineTo(172f, 205f)
                lineToRelative(19.51f, 19.52f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                close()
                moveTo(84f, 52f)
                horizontalLineToRelative(40f)
                arcToRelative(32f, 32f, 0f, false, true, 0f, 64f)
                horizontalLineTo(84f)
                close()
            }
        }.build()
        return _Prescription!!
    }

@Suppress("ObjectPropertyName")
private var _Prescription: ImageVector? = null
