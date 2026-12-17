package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.GlobeStand: ImageVector
    get() {
        if (_GlobeStand != null) {
            return _GlobeStand!!
        }
        _GlobeStand = ImageVector.Builder(
            name = "GlobeStand",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(48f, 96f)
                arcToRelative(80f, 80f, 0f, true, true, 80f, 80f)
                arcTo(80.09f, 80.09f, 0f, false, true, 48f, 96f)
                close()
                moveToRelative(146.46f, 69.28f)
                arcTo(96f, 96f, 0f, false, true, 58.72f, 29.54f)
                arcTo(8f, 8f, 0f, true, false, 47.18f, 18.46f)
                arcTo(112f, 112f, 0f, false, false, 120f, 207.71f)
                verticalLineTo(224f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(136f)
                verticalLineTo(207.72f)
                arcToRelative(111.21f, 111.21f, 0f, false, false, 69.54f, -30.9f)
                arcToRelative(8f, 8f, 0f, true, false, -11.08f, -11.54f)
                close()
            }
        }.build()
        return _GlobeStand!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeStand: ImageVector? = null
