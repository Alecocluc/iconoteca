package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.GlobeStand: ImageVector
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
                moveTo(128f, 172f)
                arcTo(76f, 76f, 0f, true, false, 52f, 96f)
                arcTo(76.08f, 76.08f, 0f, false, false, 128f, 172f)
                close()
                moveToRelative(0f, -144f)
                arcTo(68f, 68f, 0f, true, true, 60f, 96f)
                arcTo(68.07f, 68.07f, 0f, false, true, 128f, 28f)
                close()
                moveToRelative(74.89f, 140.28f)
                arcToRelative(4f, 4f, 0f, false, true, -0.12f, 5.65f)
                arcToRelative(107.31f, 107.31f, 0f, false, true, -70.77f, 30f)
                verticalLineTo(228f)
                horizontalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(28f)
                verticalLineTo(203.92f)
                arcTo(108f, 108f, 0f, false, true, 50.06f, 21.23f)
                arcToRelative(4f, 4f, 0f, true, true, 5.77f, 5.54f)
                arcToRelative(100f, 100f, 0f, false, false, 141.4f, 141.39f)
                arcTo(4f, 4f, 0f, false, true, 202.89f, 168.28f)
                close()
            }
        }.build()
        return _GlobeStand!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeStand: ImageVector? = null
