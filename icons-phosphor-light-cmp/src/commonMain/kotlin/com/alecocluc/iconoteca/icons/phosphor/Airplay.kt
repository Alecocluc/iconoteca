package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Airplay: ImageVector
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
                moveTo(132.56f, 156.1f)
                arcToRelative(6f, 6f, 0f, false, false, -9.11f, 0f)
                lineToRelative(-48f, 56f)
                arcTo(6f, 6f, 0f, false, false, 80f, 222f)
                horizontalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, false, 4.56f, -9.9f)
                close()
                moveTo(93.05f, 210f)
                lineToRelative(35f, -40.78f)
                lineTo(163f, 210f)
                close()
                moveTo(230f, 64f)
                verticalLineTo(176f)
                arcToRelative(22f, 22f, 0f, false, true, -22f, 22f)
                horizontalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(16f)
                arcToRelative(10f, 10f, 0f, false, false, 10f, -10f)
                verticalLineTo(64f)
                arcToRelative(10f, 10f, 0f, false, false, -10f, -10f)
                horizontalLineTo(48f)
                arcTo(10f, 10f, 0f, false, false, 38f, 64f)
                verticalLineTo(176f)
                arcToRelative(10f, 10f, 0f, false, false, 10f, 10f)
                horizontalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(48f)
                arcToRelative(22f, 22f, 0f, false, true, -22f, -22f)
                verticalLineTo(64f)
                arcTo(22f, 22f, 0f, false, true, 48f, 42f)
                horizontalLineTo(208f)
                arcTo(22f, 22f, 0f, false, true, 230f, 64f)
                close()
            }
        }.build()
        return _Airplay!!
    }

@Suppress("ObjectPropertyName")
private var _Airplay: ImageVector? = null
