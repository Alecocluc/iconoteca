package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.RepeatOnce: ImageVector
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
                moveTo(26f, 128f)
                arcTo(70.08f, 70.08f, 0f, false, true, 96f, 58f)
                horizontalLineTo(209.51f)
                lineTo(195.76f, 44.24f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineToRelative(24f, 24f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                lineToRelative(-24f, 24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineTo(209.51f, 70f)
                horizontalLineTo(96f)
                arcToRelative(58.07f, 58.07f, 0f, false, false, -58f, 58f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
                moveToRelative(198f, -6f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                arcToRelative(58.07f, 58.07f, 0f, false, true, -58f, 58f)
                horizontalLineTo(46.49f)
                lineToRelative(13.75f, -13.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                lineToRelative(-24f, 24f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 8.48f)
                lineToRelative(24f, 24f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                lineTo(46.49f, 198f)
                horizontalLineTo(160f)
                arcToRelative(70.08f, 70.08f, 0f, false, false, 70f, -70f)
                arcTo(6f, 6f, 0f, false, false, 224f, 122f)
                close()
                moveToRelative(-88f, 36f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, false, -8.68f, -5.37f)
                lineToRelative(-16f, 8f)
                arcToRelative(6f, 6f, 0f, true, false, 5.36f, 10.73f)
                lineTo(130f, 113.7f)
                verticalLineTo(152f)
                arcTo(6f, 6f, 0f, false, false, 136f, 158f)
                close()
            }
        }.build()
        return _RepeatOnce!!
    }

@Suppress("ObjectPropertyName")
private var _RepeatOnce: ImageVector? = null
