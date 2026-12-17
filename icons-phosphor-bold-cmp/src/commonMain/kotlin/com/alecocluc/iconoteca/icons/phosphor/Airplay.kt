package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Airplay: ImageVector
    get() {
        if (_Airplay != null) {
            return _Airplay!!
        }
        _Airplay = ImageVector.Builder(
            name = "Airplay",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(137.11f, 152.19f)
                arcToRelative(12f, 12f, 0f, false, false, -18.22f, 0f)
                lineToRelative(-48f, 56f)
                arcTo(12f, 12f, 0f, false, false, 80f, 228f)
                horizontalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, false, 9.11f, -19.81f)
                close()
                moveToRelative(-31f, 51.81f)
                lineTo(128f, 178.44f)
                lineTo(149.91f, 204f)
                close()
                moveTo(236f, 64f)
                verticalLineTo(176f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, 28f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, -28f)
                verticalLineTo(64f)
                arcTo(28f, 28f, 0f, false, true, 48f, 36f)
                horizontalLineTo(208f)
                arcTo(28f, 28f, 0f, false, true, 236f, 64f)
                close()
            }
        }.build()
        return _Airplay!!
    }

@Suppress("ObjectPropertyName")
private var _Airplay: ImageVector? = null
