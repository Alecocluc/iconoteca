package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Bandaids: ImageVector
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
                moveTo(116f, 128f)
                arcToRelative(12f, 12f, 0f, true, false, 24f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, -24f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184.57f, 128f)
                lineToRelative(27.71f, -27.72f)
                arcToRelative(40f, 40f, 0f, true, false, -56.56f, -56.56f)
                lineTo(128f, 71.43f)
                lineTo(100.28f, 43.72f)
                arcToRelative(40f, 40f, 0f, true, false, -56.56f, 56.56f)
                lineTo(71.43f, 128f)
                lineTo(43.72f, 155.72f)
                arcToRelative(40f, 40f, 0f, true, false, 56.56f, 56.56f)
                lineTo(128f, 184.57f)
                lineToRelative(27.72f, 27.71f)
                arcToRelative(40f, 40f, 0f, true, false, 56.56f, -56.56f)
                close()
                moveTo(128f, 94.06f)
                lineTo(161.94f, 128f)
                lineTo(128f, 161.94f)
                lineTo(94.06f, 128f)
                close()
                moveToRelative(39f, -39f)
                arcTo(24f, 24f, 0f, true, true, 201f, 89f)
                lineToRelative(-27.72f, 27.72f)
                lineTo(139.31f, 82.75f)
                close()
                moveTo(89f, 201f)
                arcTo(24f, 24f, 0f, true, true, 55f, 167f)
                lineToRelative(27.72f, -27.72f)
                lineToRelative(33.94f, 33.94f)
                close()
            }
        }.build()
        return _Bandaids!!
    }

@Suppress("ObjectPropertyName")
private var _Bandaids: ImageVector? = null
