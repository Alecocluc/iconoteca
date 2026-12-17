package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PokerChip: ImageVector
    get() {
        if (_PokerChip != null) {
            return _PokerChip!!
        }
        _PokerChip = ImageVector.Builder(
            name = "PokerChip",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(0f, 152f)
                arcToRelative(52f, 52f, 0f, true, true, 52f, -52f)
                arcTo(52.06f, 52.06f, 0f, false, true, 128f, 180f)
                close()
                moveToRelative(39.47f, -97.13f)
                arcTo(59.7f, 59.7f, 0f, false, false, 132f, 68.15f)
                verticalLineTo(36.09f)
                arcToRelative(91.64f, 91.64f, 0f, false, true, 58.13f, 24.12f)
                close()
                moveTo(124f, 68.15f)
                arcTo(59.7f, 59.7f, 0f, false, false, 88.53f, 82.87f)
                lineTo(65.87f, 60.21f)
                arcTo(91.64f, 91.64f, 0f, false, true, 124f, 36.09f)
                close()
                moveTo(82.87f, 88.53f)
                arcTo(59.7f, 59.7f, 0f, false, false, 68.15f, 124f)
                horizontalLineTo(36.09f)
                arcTo(91.64f, 91.64f, 0f, false, true, 60.21f, 65.87f)
                close()
                moveTo(68.15f, 132f)
                arcToRelative(59.7f, 59.7f, 0f, false, false, 14.72f, 35.47f)
                lineTo(60.21f, 190.13f)
                arcTo(91.64f, 91.64f, 0f, false, true, 36.09f, 132f)
                close()
                moveToRelative(20.38f, 41.13f)
                arcTo(59.7f, 59.7f, 0f, false, false, 124f, 187.85f)
                verticalLineToRelative(32.06f)
                arcToRelative(91.64f, 91.64f, 0f, false, true, -58.13f, -24.12f)
                close()
                moveTo(132f, 187.85f)
                arcToRelative(59.7f, 59.7f, 0f, false, false, 35.47f, -14.72f)
                lineToRelative(22.66f, 22.66f)
                arcTo(91.64f, 91.64f, 0f, false, true, 132f, 219.91f)
                close()
                moveToRelative(41.13f, -20.38f)
                arcTo(59.7f, 59.7f, 0f, false, false, 187.85f, 132f)
                horizontalLineToRelative(32.06f)
                arcToRelative(91.64f, 91.64f, 0f, false, true, -24.12f, 58.13f)
                close()
                moveTo(187.85f, 124f)
                arcToRelative(59.7f, 59.7f, 0f, false, false, -14.72f, -35.47f)
                lineToRelative(22.66f, -22.66f)
                arcTo(91.64f, 91.64f, 0f, false, true, 219.91f, 124f)
                close()
            }
        }.build()
        return _PokerChip!!
    }

@Suppress("ObjectPropertyName")
private var _PokerChip: ImageVector? = null
