package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.GlobeStand: ImageVector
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
                moveToRelative(0f, -128f)
                arcTo(52f, 52f, 0f, true, true, 76f, 96f)
                arcTo(52.06f, 52.06f, 0f, false, true, 128f, 44f)
                close()
                moveToRelative(12f, 167.38f)
                verticalLineTo(220f)
                horizontalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(-8.62f)
                arcTo(116f, 116f, 0f, false, true, 12f, 97.12f)
                arcTo(115.3f, 115.3f, 0f, false, true, 44.29f, 15.69f)
                arcTo(12f, 12f, 0f, true, true, 61.6f, 32.31f)
                arcTo(92f, 92f, 0f, false, false, 191.69f, 162.39f)
                arcToRelative(12f, 12f, 0f, true, true, 16.62f, 17.31f)
                arcTo(115.12f, 115.12f, 0f, false, true, 140f, 211.38f)
                close()
            }
        }.build()
        return _GlobeStand!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeStand: ImageVector? = null
