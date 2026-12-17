package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Globe: ImageVector
    get() {
        if (_Globe != null) {
            return _Globe!!
        }
        _Globe = ImageVector.Builder(
            name = "Globe",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveTo(107.07f, 172f)
                horizontalLineToRelative(41.86f)
                arcTo(115.75f, 115.75f, 0f, false, true, 128f, 209.85f)
                arcTo(115.75f, 115.75f, 0f, false, true, 107.07f, 172f)
                close()
                moveToRelative(-5.66f, -24f)
                arcToRelative(142.55f, 142.55f, 0f, false, true, 0f, -40f)
                horizontalLineToRelative(53.18f)
                arcToRelative(142.55f, 142.55f, 0f, false, true, 0f, 40f)
                close()
                moveTo(44f, 128f)
                arcToRelative(83.49f, 83.49f, 0f, false, true, 2.43f, -20f)
                horizontalLineTo(77.22f)
                arcToRelative(164.54f, 164.54f, 0f, false, false, 0f, 40f)
                horizontalLineTo(46.43f)
                arcTo(83.49f, 83.49f, 0f, false, true, 44f, 128f)
                close()
                moveTo(148.93f, 84f)
                horizontalLineTo(107.07f)
                arcTo(115.75f, 115.75f, 0f, false, true, 128f, 46.15f)
                arcTo(115.75f, 115.75f, 0f, false, true, 148.93f, 84f)
                close()
                moveToRelative(29.85f, 24f)
                horizontalLineToRelative(30.79f)
                arcToRelative(83.52f, 83.52f, 0f, false, true, 0f, 40f)
                horizontalLineTo(178.78f)
                arcToRelative(164.54f, 164.54f, 0f, false, false, 0f, -40f)
                close()
                moveToRelative(20.74f, -24f)
                horizontalLineTo(174f)
                arcToRelative(148.59f, 148.59f, 0f, false, false, -13.95f, -33.63f)
                arcTo(84.5f, 84.5f, 0f, false, true, 199.52f, 84f)
                close()
                moveTo(96f, 50.37f)
                arcTo(148.59f, 148.59f, 0f, false, false, 82f, 84f)
                horizontalLineTo(56.48f)
                arcTo(84.5f, 84.5f, 0f, false, true, 96f, 50.37f)
                close()
                moveTo(56.48f, 172f)
                horizontalLineTo(82f)
                arcToRelative(148.59f, 148.59f, 0f, false, false, 14f, 33.63f)
                arcTo(84.5f, 84.5f, 0f, false, true, 56.48f, 172f)
                close()
                moveToRelative(103.57f, 33.63f)
                arcTo(148.59f, 148.59f, 0f, false, false, 174f, 172f)
                horizontalLineToRelative(25.52f)
                arcTo(84.5f, 84.5f, 0f, false, true, 160.05f, 205.63f)
                close()
            }
        }.build()
        return _Globe!!
    }

@Suppress("ObjectPropertyName")
private var _Globe: ImageVector? = null
