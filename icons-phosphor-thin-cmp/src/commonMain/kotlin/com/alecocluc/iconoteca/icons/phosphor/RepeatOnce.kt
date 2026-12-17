package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.RepeatOnce: ImageVector
    get() {
        if (_RepeatOnce != null) {
            return _RepeatOnce!!
        }
        _RepeatOnce = ImageVector.Builder(
            name = "RepeatOnce",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(28f, 128f)
                arcTo(68.07f, 68.07f, 0f, false, true, 96f, 60f)
                horizontalLineTo(214.34f)
                lineTo(197.17f, 42.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineToRelative(24f, 24f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.66f)
                lineToRelative(-24f, 24f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineTo(214.34f, 68f)
                horizontalLineTo(96f)
                arcToRelative(60.07f, 60.07f, 0f, false, false, -60f, 60f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(196f, -4f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                arcToRelative(60.07f, 60.07f, 0f, false, true, -60f, 60f)
                horizontalLineTo(41.66f)
                lineToRelative(17.17f, -17.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, -5.66f)
                lineToRelative(-24f, 24f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 5.66f)
                lineToRelative(24f, 24f)
                arcToRelative(4f, 4f, 0f, true, false, 5.66f, -5.66f)
                lineTo(41.66f, 196f)
                horizontalLineTo(160f)
                arcToRelative(68.07f, 68.07f, 0f, false, false, 68f, -68f)
                arcTo(4f, 4f, 0f, false, false, 224f, 124f)
                close()
                moveToRelative(-88f, 32f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, false, -5.79f, -3.58f)
                lineToRelative(-16f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 3.58f, 7.16f)
                lineToRelative(10.21f, -5.1f)
                verticalLineTo(152f)
                arcTo(4f, 4f, 0f, false, false, 136f, 156f)
                close()
            }
        }.build()
        return _RepeatOnce!!
    }

@Suppress("ObjectPropertyName")
private var _RepeatOnce: ImageVector? = null
