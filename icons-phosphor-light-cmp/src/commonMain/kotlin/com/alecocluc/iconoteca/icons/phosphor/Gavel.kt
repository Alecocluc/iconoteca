package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Gavel: ImageVector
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
                moveTo(241.91f, 118.1f)
                lineToRelative(-16f, -16f)
                arcToRelative(14f, 14f, 0f, false, false, -19.55f, -0.23f)
                lineTo(154.13f, 49.64f)
                arcToRelative(14f, 14f, 0f, false, false, -0.23f, -19.55f)
                lineToRelative(-16f, -16f)
                arcToRelative(14f, 14f, 0f, false, false, -19.8f, 0f)
                lineToRelative(-64f, 64f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, 19.8f)
                lineToRelative(16f, 16f)
                arcToRelative(14f, 14f, 0f, false, false, 19.55f, 0.23f)
                lineTo(99.52f, 124f)
                lineTo(32.73f, 190.79f)
                arcToRelative(23f, 23f, 0f, false, false, 32.48f, 32.49f)
                lineTo(132f, 156.49f)
                lineToRelative(9.87f, 9.87f)
                arcToRelative(14f, 14f, 0f, false, false, 0.23f, 19.55f)
                lineToRelative(16f, 16f)
                arcToRelative(14f, 14f, 0f, false, false, 19.8f, 0f)
                lineToRelative(64f, -64f)
                arcTo(14f, 14f, 0f, false, false, 241.91f, 118.1f)
                close()
                moveToRelative(-91.56f, 39.76f)
                lineToRelative(-52.21f, -52.2f)
                lineToRelative(47.52f, -47.52f)
                lineToRelative(52.2f, 52.2f)
                close()
                moveTo(78.59f, 105.41f)
                lineToRelative(-16f, -16f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.83f)
                lineToRelative(64f, -64f)
                arcToRelative(2f, 2f, 0f, false, true, 2.83f, 0f)
                lineToRelative(16f, 16f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 2.83f)
                lineToRelative(-64f, 64f)
                arcTo(2f, 2f, 0f, false, true, 78.59f, 105.41f)
                close()
                moveTo(56.73f, 214.8f)
                arcToRelative(11f, 11f, 0f, false, true, -15.52f, -15.52f)
                lineTo(108f, 132.49f)
                lineTo(123.52f, 148f)
                close()
                moveToRelative(176.69f, -85.38f)
                lineToRelative(-64f, 64f)
                arcToRelative(2f, 2f, 0f, false, true, -2.83f, 0f)
                lineToRelative(-16f, -16f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.83f)
                lineToRelative(64f, -64f)
                arcToRelative(2f, 2f, 0f, false, true, 2.83f, 0f)
                lineToRelative(16f, 16f)
                arcTo(2f, 2f, 0f, false, true, 233.42f, 129.42f)
                close()
            }
        }.build()
        return _Gavel!!
    }

@Suppress("ObjectPropertyName")
private var _Gavel: ImageVector? = null
