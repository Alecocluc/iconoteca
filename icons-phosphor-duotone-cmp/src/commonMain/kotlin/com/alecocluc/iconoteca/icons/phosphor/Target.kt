package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Target: ImageVector
    get() {
        if (_Target != null) {
            return _Target!!
        }
        _Target = ImageVector.Builder(
            name = "Target",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(176f, 128f)
                arcToRelative(48f, 48f, 0f, true, true, -48f, -48f)
                arcTo(48f, 48f, 0f, false, true, 176f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(221.87f, 83.16f)
                arcTo(104.1f, 104.1f, 0f, true, true, 195.67f, 49f)
                lineToRelative(22.67f, -22.68f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineToRelative(-96f, 96f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineToRelative(27.72f, -27.72f)
                arcToRelative(40f, 40f, 0f, true, false, 17.87f, 31.09f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, -0.9f)
                arcToRelative(56f, 56f, 0f, true, true, -22.38f, -41.65f)
                lineTo(184.3f, 60.39f)
                arcToRelative(87.88f, 87.88f, 0f, true, false, 23.13f, 29.67f)
                arcToRelative(8f, 8f, 0f, false, true, 14.44f, -6.9f)
                close()
            }
        }.build()
        return _Target!!
    }

@Suppress("ObjectPropertyName")
private var _Target: ImageVector? = null
