package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Bandaids: ImageVector
    get() {
        if (_Bandaids != null) {
            return _Bandaids!!
        }
        _Bandaids = ImageVector.Builder(
            name = "Bandaids",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(178.91f, 128f)
                lineToRelative(30.55f, -30.54f)
                arcToRelative(36f, 36f, 0f, false, false, -50.92f, -50.92f)
                lineTo(128f, 77.09f)
                lineTo(97.46f, 46.54f)
                arcTo(36f, 36f, 0f, false, false, 46.54f, 97.46f)
                lineTo(77.09f, 128f)
                lineTo(46.54f, 158.54f)
                arcToRelative(36f, 36f, 0f, false, false, 50.92f, 50.92f)
                lineTo(128f, 178.91f)
                lineToRelative(30.54f, 30.55f)
                arcToRelative(36f, 36f, 0f, false, false, 50.92f, -50.92f)
                close()
                moveTo(164.2f, 52.2f)
                arcToRelative(28f, 28f, 0f, false, true, 39.6f, 39.6f)
                lineToRelative(-30.55f, 30.54f)
                lineTo(133.66f, 82.75f)
                close()
                moveToRelative(3.4f, 75.8f)
                lineTo(128f, 167.6f)
                lineTo(88.4f, 128f)
                lineTo(128f, 88.4f)
                close()
                moveTo(52.2f, 91.8f)
                arcTo(28f, 28f, 0f, false, true, 91.8f, 52.2f)
                lineToRelative(30.54f, 30.55f)
                lineTo(82.75f, 122.34f)
                close()
                moveToRelative(39.6f, 112f)
                arcToRelative(28f, 28f, 0f, false, true, -39.6f, -39.6f)
                lineToRelative(30.55f, -30.54f)
                lineToRelative(39.59f, 39.59f)
                close()
                moveToRelative(112f, 0f)
                arcToRelative(28f, 28f, 0f, false, true, -39.6f, 0f)
                lineToRelative(-30.54f, -30.55f)
                lineToRelative(39.59f, -39.59f)
                lineTo(203.8f, 164.2f)
                arcToRelative(28f, 28f, 0f, false, true, 0f, 39.6f)
                close()
                moveTo(120f, 128f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 120f, 128f)
                close()
            }
        }.build()
        return _Bandaids!!
    }

@Suppress("ObjectPropertyName")
private var _Bandaids: ImageVector? = null
