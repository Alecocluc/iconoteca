package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Gavel: ImageVector
    get() {
        if (_Gavel != null) {
            return _Gavel!!
        }
        _Gavel = ImageVector.Builder(
            name = "Gavel",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240.49f, 119.52f)
                lineToRelative(-16f, -16f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineToRelative(-1.17f, 1.17f)
                lineToRelative(-55f, -55f)
                lineToRelative(1.18f, -1.17f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -17f)
                lineToRelative(-16f, -16f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineToRelative(-64f, 64f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 17f)
                lineToRelative(16f, 16f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineToRelative(1.17f, -1.18f)
                lineTo(102.34f, 124f)
                lineToRelative(-68.2f, 68.21f)
                arcTo(21f, 21f, 0f, false, false, 63.8f, 221.87f)
                lineTo(132f, 153.66f)
                lineToRelative(12.69f, 12.69f)
                lineToRelative(-1.18f, 1.17f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 17f)
                lineToRelative(16f, 16f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineToRelative(64f, -64f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -17f)
                close()
                moveTo(77.17f, 106.83f)
                lineToRelative(-16f, -16f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.66f)
                lineToRelative(64f, -64f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                lineToRelative(16f, 16f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.65f)
                lineToRelative(-64f, 64f)
                arcTo(4f, 4f, 0f, false, true, 77.17f, 106.83f)
                close()
                moveToRelative(-19f, 109.38f)
                arcTo(13f, 13f, 0f, true, true, 39.8f, 197.87f)
                lineTo(108f, 129.66f)
                lineTo(126.34f, 148f)
                close()
                moveTo(95.31f, 105.66f)
                lineToRelative(50.35f, -50.35f)
                lineToRelative(55f, 55f)
                lineToRelative(-50.35f, 50.35f)
                close()
                moveToRelative(139.52f, 25.17f)
                lineToRelative(-64f, 64f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineToRelative(-16f, -16f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.65f)
                lineToRelative(64f, -64f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                lineToRelative(16f, 16f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.66f)
                close()
            }
        }.build()
        return _Gavel!!
    }

@Suppress("ObjectPropertyName")
private var _Gavel: ImageVector? = null
