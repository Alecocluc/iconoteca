package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PokerChip: ImageVector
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
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(0f, 144f)
                arcToRelative(36f, 36f, 0f, true, true, 36f, -36f)
                arcTo(36f, 36f, 0f, false, true, 128f, 164f)
                close()
                moveToRelative(33.06f, -86f)
                arcTo(59.51f, 59.51f, 0f, false, false, 140f, 69.21f)
                verticalLineTo(44.87f)
                arcToRelative(83.55f, 83.55f, 0f, false, true, 38.28f, 15.88f)
                close()
                moveTo(116f, 69.21f)
                arcTo(59.51f, 59.51f, 0f, false, false, 94.94f, 78f)
                lineTo(77.72f, 60.75f)
                arcTo(83.55f, 83.55f, 0f, false, true, 116f, 44.87f)
                close()
                moveTo(78f, 94.94f)
                arcTo(59.51f, 59.51f, 0f, false, false, 69.21f, 116f)
                horizontalLineTo(44.87f)
                arcTo(83.59f, 83.59f, 0f, false, true, 60.75f, 77.72f)
                close()
                moveTo(69.21f, 140f)
                arcTo(59.51f, 59.51f, 0f, false, false, 78f, 161.06f)
                lineTo(60.75f, 178.28f)
                arcTo(83.59f, 83.59f, 0f, false, true, 44.87f, 140f)
                close()
                moveToRelative(25.73f, 38f)
                arcTo(59.51f, 59.51f, 0f, false, false, 116f, 186.79f)
                verticalLineToRelative(24.34f)
                arcToRelative(83.55f, 83.55f, 0f, false, true, -38.28f, -15.88f)
                close()
                moveTo(140f, 186.79f)
                arcTo(59.51f, 59.51f, 0f, false, false, 161.06f, 178f)
                lineToRelative(17.22f, 17.22f)
                arcTo(83.55f, 83.55f, 0f, false, true, 140f, 211.13f)
                close()
                moveToRelative(38f, -25.73f)
                arcTo(59.51f, 59.51f, 0f, false, false, 186.79f, 140f)
                horizontalLineToRelative(24.34f)
                arcToRelative(83.59f, 83.59f, 0f, false, true, -15.88f, 38.28f)
                close()
                moveTo(186.79f, 116f)
                arcTo(59.51f, 59.51f, 0f, false, false, 178f, 94.94f)
                lineToRelative(17.22f, -17.22f)
                arcTo(83.59f, 83.59f, 0f, false, true, 211.13f, 116f)
                close()
            }
        }.build()
        return _PokerChip!!
    }

@Suppress("ObjectPropertyName")
private var _PokerChip: ImageVector? = null
