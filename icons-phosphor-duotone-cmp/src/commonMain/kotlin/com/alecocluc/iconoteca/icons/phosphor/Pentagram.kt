package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Pentagram: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(228.69f, 102.47f)
                lineToRelative(-54.21f, 39f)
                lineToRelative(20.77f, 64f)
                arcToRelative(8f, 8f, 0f, false, true, -12.31f, 8.95f)
                lineTo(128f, 174.91f)
                lineTo(73.06f, 214.44f)
                arcToRelative(8f, 8f, 0f, false, true, -12.31f, -8.95f)
                lineToRelative(20.77f, -64f)
                lineToRelative(-54.21f, -39f)
                arcTo(8f, 8f, 0f, false, true, 32f, 88f)
                horizontalLineTo(98.87f)
                lineToRelative(21.52f, -66.32f)
                arcToRelative(7.94f, 7.94f, 0f, false, true, 15.22f, 0f)
                lineTo(157.13f, 88f)
                horizontalLineTo(224f)
                arcTo(8f, 8f, 0f, false, true, 228.69f, 102.47f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(239.2f, 91.06f)
                arcTo(15.76f, 15.76f, 0f, false, false, 224f, 80f)
                horizontalLineToRelative(-61f)
                lineToRelative(-19.7f, -60.74f)
                arcToRelative(15.94f, 15.94f, 0f, false, false, -30.46f, -0.05f)
                lineTo(93.06f, 80f)
                horizontalLineTo(32f)
                arcToRelative(16f, 16f, 0f, false, false, -9.38f, 29f)
                lineToRelative(49.47f, 35.59f)
                lineTo(53.14f, 203f)
                arcTo(15.77f, 15.77f, 0f, false, false, 59f, 220.91f)
                arcToRelative(15.77f, 15.77f, 0f, false, false, 18.78f, 0f)
                lineTo(128f, 184.77f)
                lineToRelative(50.24f, 36.14f)
                arcTo(16f, 16f, 0f, false, false, 202.86f, 203f)
                lineToRelative(-19f, -58.46f)
                lineToRelative(49.5f, -35.62f)
                arcTo(15.76f, 15.76f, 0f, false, false, 239.2f, 91.06f)
                close()
                moveTo(128f, 24.15f)
                lineTo(146.12f, 80f)
                horizontalLineTo(109.88f)
                close()
                moveTo(32f, 96f)
                horizontalLineTo(87.87f)
                lineTo(77.3f, 128.58f)
                close()
                moveTo(68.36f, 208f)
                horizontalLineToRelative(0f)
                lineToRelative(17.39f, -53.59f)
                lineToRelative(28.55f, 20.54f)
                close()
                moveToRelative(22.57f, -69.57f)
                lineTo(104.69f, 96f)
                horizontalLineToRelative(46.62f)
                lineToRelative(13.76f, 42.39f)
                lineTo(128f, 165.06f)
                close()
                moveTo(187.64f, 208f)
                lineToRelative(0f, 0f)
                lineToRelative(-45.91f, -33f)
                lineToRelative(28.55f, -20.54f)
                close()
                moveToRelative(-8.94f, -79.38f)
                lineTo(168.13f, 96f)
                horizontalLineTo(224f)
                close()
            }
        }.build()
        return _Pentagram!!
    }

@Suppress("ObjectPropertyName")
private var _Pentagram: ImageVector? = null
