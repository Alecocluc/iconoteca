package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Pentagram: ImageVector
    get() {
        if (_Pentagram != null) {
            return _Pentagram!!
        }
        _Pentagram = ImageVector.Builder(
            name = "Pentagram",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(239.18f, 91.05f)
                arcTo(15.75f, 15.75f, 0f, false, false, 224f, 80f)
                horizontalLineToRelative(-61f)
                lineTo(143.23f, 19.26f)
                arcToRelative(15.93f, 15.93f, 0f, false, false, -30.45f, -0.05f)
                lineTo(93.06f, 80f)
                horizontalLineTo(32f)
                arcToRelative(16f, 16f, 0f, false, false, -9.37f, 29f)
                lineToRelative(49.46f, 35.58f)
                lineTo(53.15f, 203f)
                arcTo(15.75f, 15.75f, 0f, false, false, 59f, 220.88f)
                arcToRelative(15.74f, 15.74f, 0f, false, false, 18.77f, 0f)
                lineTo(128f, 184.75f)
                lineToRelative(50.23f, 36.13f)
                arcTo(16f, 16f, 0f, false, false, 202.85f, 203f)
                lineToRelative(-19f, -58.46f)
                lineToRelative(49.49f, -35.61f)
                arcTo(15.74f, 15.74f, 0f, false, false, 239.18f, 91.05f)
                close()
                moveTo(128f, 24.15f)
                lineTo(146.12f, 80f)
                horizontalLineTo(109.88f)
                close()
                moveTo(32f, 96f)
                horizontalLineTo(87.87f)
                lineTo(77.3f, 128.56f)
                close()
                moveToRelative(36.34f, 112f)
                horizontalLineToRelative(0f)
                lineToRelative(17.39f, -53.59f)
                lineToRelative(28.54f, 20.54f)
                close()
                moveToRelative(22.57f, -69.57f)
                lineTo(104.69f, 96f)
                horizontalLineToRelative(46.62f)
                lineToRelative(13.75f, 42.38f)
                lineTo(128f, 165f)
                close()
                moveToRelative(96.69f, 69.57f)
                lineToRelative(0f, 0f)
                lineToRelative(-45.9f, -33f)
                lineToRelative(28.54f, -20.54f)
                close()
                moveToRelative(-8.93f, -79.38f)
                lineTo(168.13f, 96f)
                horizontalLineTo(224f)
                close()
            }
        }.build()
        return _Pentagram!!
    }

@Suppress("ObjectPropertyName")
private var _Pentagram: ImageVector? = null
