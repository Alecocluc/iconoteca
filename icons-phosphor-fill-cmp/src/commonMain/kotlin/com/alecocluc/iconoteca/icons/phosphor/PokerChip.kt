package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.PokerChip: ImageVector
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
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveTo(60.4f, 71.72f)
                lineTo(77.47f, 88.79f)
                arcToRelative(63.66f, 63.66f, 0f, false, false, -13f, 31.21f)
                horizontalLineTo(40.37f)
                arcTo(87.6f, 87.6f, 0f, false, true, 60.4f, 71.72f)
                close()
                moveTo(40.37f, 136f)
                horizontalLineTo(64.52f)
                arcToRelative(63.66f, 63.66f, 0f, false, false, 13f, 31.21f)
                lineTo(60.4f, 184.28f)
                arcTo(87.6f, 87.6f, 0f, false, true, 40.37f, 136f)
                close()
                moveTo(120f, 215.63f)
                arcToRelative(87.6f, 87.6f, 0f, false, true, -48.28f, -20f)
                lineToRelative(17.07f, -17.07f)
                arcTo(63.66f, 63.66f, 0f, false, false, 120f, 191.48f)
                close()
                moveToRelative(0f, -151.11f)
                arcToRelative(63.66f, 63.66f, 0f, false, false, -31.21f, 13f)
                lineTo(71.72f, 60.4f)
                arcToRelative(87.6f, 87.6f, 0f, false, true, 48.28f, -20f)
                close()
                moveTo(215.63f, 120f)
                horizontalLineTo(191.48f)
                arcToRelative(63.66f, 63.66f, 0f, false, false, -12.95f, -31.21f)
                lineTo(195.6f, 71.72f)
                arcTo(87.6f, 87.6f, 0f, false, true, 215.63f, 120f)
                close()
                moveTo(136f, 40.37f)
                arcToRelative(87.6f, 87.6f, 0f, false, true, 48.28f, 20f)
                lineTo(167.21f, 77.47f)
                arcToRelative(63.66f, 63.66f, 0f, false, false, -31.21f, -13f)
                close()
                moveToRelative(0f, 175.26f)
                verticalLineTo(191.48f)
                arcToRelative(63.66f, 63.66f, 0f, false, false, 31.21f, -12.95f)
                lineToRelative(17.07f, 17.07f)
                arcTo(87.6f, 87.6f, 0f, false, true, 136f, 215.63f)
                close()
                moveToRelative(59.6f, -31.35f)
                lineToRelative(-17.07f, -17.07f)
                arcTo(63.66f, 63.66f, 0f, false, false, 191.48f, 136f)
                horizontalLineToRelative(24.15f)
                arcTo(87.6f, 87.6f, 0f, false, true, 195.6f, 184.28f)
                close()
            }
        }.build()
        return _PokerChip!!
    }

@Suppress("ObjectPropertyName")
private var _PokerChip: ImageVector? = null
