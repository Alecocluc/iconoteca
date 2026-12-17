package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Dog: ImageVector
    get() {
        if (_Dog != null) {
            return _Dog!!
        }
        _Dog = ImageVector.Builder(
            name = "Dog",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(100f, 140f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 100f, 140f)
                close()
                moveToRelative(64f, 8f)
                arcToRelative(8f, 8f, 0f, true, false, -8f, -8f)
                arcTo(8f, 8f, 0f, false, false, 164f, 148f)
                close()
                moveToRelative(64.94f, -9.11f)
                arcToRelative(12.12f, 12.12f, 0f, false, true, -5f, 1.11f)
                arcToRelative(11.83f, 11.83f, 0f, false, true, -9.35f, -4.62f)
                lineTo(212f, 132.09f)
                verticalLineTo(184f)
                arcToRelative(36f, 36f, 0f, false, true, -36f, 36f)
                horizontalLineTo(80f)
                arcToRelative(36f, 36f, 0f, false, true, -36f, -36f)
                verticalLineTo(132.09f)
                lineToRelative(-2.53f, 3.27f)
                arcTo(11.88f, 11.88f, 0f, false, true, 32.1f, 140f)
                arcToRelative(12.08f, 12.08f, 0f, false, true, -5f, -1.11f)
                arcToRelative(11.82f, 11.82f, 0f, false, true, -6.84f, -13.14f)
                lineToRelative(16.42f, -88f)
                arcToRelative(12f, 12f, 0f, false, true, 14.7f, -9.43f)
                lineToRelative(0.16f, 0f)
                lineTo(104.58f, 44f)
                horizontalLineToRelative(46.84f)
                lineTo(204.5f, 28.4f)
                lineToRelative(0.16f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, 14.7f, 9.43f)
                lineToRelative(16.42f, 88f)
                arcTo(11.81f, 11.81f, 0f, false, true, 228.94f, 138.89f)
                close()
                moveTo(97.25f, 50.18f)
                lineTo(49.34f, 36.1f)
                arcToRelative(4.18f, 4.18f, 0f, false, false, -0.92f, -0.1f)
                arcToRelative(4f, 4f, 0f, false, false, -3.92f, 3.26f)
                lineToRelative(-16.42f, 88f)
                arcToRelative(4f, 4f, 0f, false, false, 7.08f, 3.22f)
                close()
                moveTo(204f, 121.75f)
                lineTo(150f, 52f)
                horizontalLineTo(106f)
                lineTo(52f, 121.75f)
                verticalLineTo(184f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineToRelative(44f)
                verticalLineTo(193.66f)
                lineToRelative(-14.83f, -14.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(128f, 186.34f)
                lineToRelative(13.17f, -13.17f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 5.66f)
                lineTo(132f, 193.66f)
                verticalLineTo(212f)
                horizontalLineToRelative(44f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, -28f)
                close()
                moveToRelative(23.92f, 5.48f)
                lineToRelative(-16.42f, -88f)
                arcToRelative(4f, 4f, 0f, false, false, -4.84f, -3.16f)
                lineTo(158.75f, 50.18f)
                lineToRelative(62.11f, 80.28f)
                arcToRelative(4f, 4f, 0f, false, false, 7.06f, -3.23f)
                close()
            }
        }.build()
        return _Dog!!
    }

@Suppress("ObjectPropertyName")
private var _Dog: ImageVector? = null
