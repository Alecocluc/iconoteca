package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PokerChip: ImageVector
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
                moveTo(128f, 26f)
                arcTo(102f, 102f, 0f, true, false, 230f, 128f)
                arcTo(102.12f, 102.12f, 0f, false, false, 128f, 26f)
                close()
                moveToRelative(0f, 152f)
                arcToRelative(50f, 50f, 0f, true, true, 50f, -50f)
                arcTo(50.06f, 50.06f, 0f, false, true, 128f, 178f)
                close()
                moveToRelative(39.37f, -97.86f)
                arcTo(61.68f, 61.68f, 0f, false, false, 134f, 66.3f)
                verticalLineTo(38.2f)
                arcToRelative(89.64f, 89.64f, 0f, false, true, 53.22f, 22.09f)
                close()
                moveTo(122f, 66.3f)
                arcTo(61.68f, 61.68f, 0f, false, false, 88.63f, 80.14f)
                lineTo(68.78f, 60.29f)
                arcTo(89.64f, 89.64f, 0f, false, true, 122f, 38.2f)
                close()
                moveTo(80.14f, 88.63f)
                arcTo(61.68f, 61.68f, 0f, false, false, 66.3f, 122f)
                horizontalLineTo(38.2f)
                arcTo(89.61f, 89.61f, 0f, false, true, 60.29f, 68.78f)
                close()
                moveTo(66.3f, 134f)
                arcToRelative(61.68f, 61.68f, 0f, false, false, 13.84f, 33.37f)
                lineTo(60.29f, 187.22f)
                arcTo(89.61f, 89.61f, 0f, false, true, 38.2f, 134f)
                close()
                moveToRelative(22.33f, 41.86f)
                arcTo(61.68f, 61.68f, 0f, false, false, 122f, 189.7f)
                verticalLineToRelative(28.1f)
                arcToRelative(89.64f, 89.64f, 0f, false, true, -53.22f, -22.09f)
                close()
                moveTo(134f, 189.7f)
                arcToRelative(61.68f, 61.68f, 0f, false, false, 33.37f, -13.84f)
                lineToRelative(19.85f, 19.85f)
                arcTo(89.64f, 89.64f, 0f, false, true, 134f, 217.8f)
                close()
                moveToRelative(41.86f, -22.33f)
                arcTo(61.68f, 61.68f, 0f, false, false, 189.7f, 134f)
                horizontalLineToRelative(28.1f)
                arcToRelative(89.61f, 89.61f, 0f, false, true, -22.09f, 53.22f)
                close()
                moveTo(189.7f, 122f)
                arcToRelative(61.68f, 61.68f, 0f, false, false, -13.84f, -33.37f)
                lineToRelative(19.85f, -19.85f)
                arcTo(89.61f, 89.61f, 0f, false, true, 217.8f, 122f)
                close()
            }
        }.build()
        return _PokerChip!!
    }

@Suppress("ObjectPropertyName")
private var _PokerChip: ImageVector? = null
