package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PokerChip: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 32f)
                arcToRelative(96f, 96f, 0f, true, false, 96f, 96f)
                arcTo(96f, 96f, 0f, false, false, 128f, 32f)
                close()
                moveToRelative(0f, 152f)
                arcToRelative(56f, 56f, 0f, true, true, 56f, -56f)
                arcTo(56f, 56f, 0f, false, true, 128f, 184f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(0f, 152f)
                arcToRelative(48f, 48f, 0f, true, true, 48f, -48f)
                arcTo(48.05f, 48.05f, 0f, false, true, 128f, 176f)
                close()
                moveToRelative(39.21f, -98.53f)
                arcToRelative(63.66f, 63.66f, 0f, false, false, -31.21f, -13f)
                verticalLineTo(40.37f)
                arcToRelative(87.6f, 87.6f, 0f, false, true, 48.28f, 20f)
                close()
                moveTo(120f, 64.52f)
                arcToRelative(63.66f, 63.66f, 0f, false, false, -31.21f, 13f)
                lineTo(71.72f, 60.4f)
                arcToRelative(87.6f, 87.6f, 0f, false, true, 48.28f, -20f)
                close()
                moveTo(77.47f, 88.79f)
                arcToRelative(63.66f, 63.66f, 0f, false, false, -13f, 31.21f)
                horizontalLineTo(40.37f)
                arcToRelative(87.6f, 87.6f, 0f, false, true, 20f, -48.28f)
                close()
                moveTo(64.52f, 136f)
                arcToRelative(63.66f, 63.66f, 0f, false, false, 13f, 31.21f)
                lineTo(60.4f, 184.28f)
                arcToRelative(87.6f, 87.6f, 0f, false, true, -20f, -48.28f)
                close()
                moveToRelative(24.27f, 42.53f)
                arcTo(63.66f, 63.66f, 0f, false, false, 120f, 191.48f)
                verticalLineToRelative(24.15f)
                arcToRelative(87.6f, 87.6f, 0f, false, true, -48.28f, -20f)
                close()
                moveTo(136f, 191.48f)
                arcToRelative(63.66f, 63.66f, 0f, false, false, 31.21f, -12.95f)
                lineToRelative(17.07f, 17.07f)
                arcToRelative(87.6f, 87.6f, 0f, false, true, -48.28f, 20f)
                close()
                moveToRelative(42.53f, -24.27f)
                arcTo(63.66f, 63.66f, 0f, false, false, 191.48f, 136f)
                horizontalLineToRelative(24.15f)
                arcToRelative(87.6f, 87.6f, 0f, false, true, -20f, 48.28f)
                close()
                moveTo(191.48f, 120f)
                arcToRelative(63.66f, 63.66f, 0f, false, false, -12.95f, -31.21f)
                lineTo(195.6f, 71.72f)
                arcToRelative(87.6f, 87.6f, 0f, false, true, 20f, 48.28f)
                close()
            }
        }.build()
        return _PokerChip!!
    }

@Suppress("ObjectPropertyName")
private var _PokerChip: ImageVector? = null
