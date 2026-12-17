package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Airplay: ImageVector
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
                moveTo(131f, 157.4f)
                arcToRelative(4f, 4f, 0f, false, false, -6.07f, 0f)
                lineToRelative(-48f, 56f)
                arcToRelative(4f, 4f, 0f, false, false, 3f, 6.6f)
                horizontalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, false, 3f, -6.6f)
                close()
                moveTo(88.7f, 212f)
                lineTo(128f, 166.15f)
                lineTo(167.3f, 212f)
                close()
                moveTo(228f, 64f)
                verticalLineTo(176f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(16f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 64f)
                verticalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(64f)
                arcTo(20f, 20f, 0f, false, true, 48f, 44f)
                horizontalLineTo(208f)
                arcTo(20f, 20f, 0f, false, true, 228f, 64f)
                close()
            }
        }.build()
        return _Airplay!!
    }

@Suppress("ObjectPropertyName")
private var _Airplay: ImageVector? = null
