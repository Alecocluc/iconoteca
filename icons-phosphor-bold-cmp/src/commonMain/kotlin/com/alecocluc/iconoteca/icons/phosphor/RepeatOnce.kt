package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.RepeatOnce: ImageVector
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
                moveTo(20f, 128f)
                arcTo(76.08f, 76.08f, 0f, false, true, 96f, 52f)
                horizontalLineToRelative(99f)
                lineToRelative(-3.52f, -3.51f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, -17f)
                lineToRelative(24f, 24f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 17f)
                lineToRelative(-24f, 24f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(195f, 76f)
                horizontalLineTo(96f)
                arcToRelative(52.06f, 52.06f, 0f, false, false, -52f, 52f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
                moveToRelative(204f, -12f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                arcToRelative(52.06f, 52.06f, 0f, false, true, -52f, 52f)
                horizontalLineTo(61f)
                lineToRelative(3.52f, -3.51f)
                arcToRelative(12f, 12f, 0f, true, false, -17f, -17f)
                lineToRelative(-24f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 17f)
                lineToRelative(24f, 24f)
                arcToRelative(12f, 12f, 0f, true, false, 17f, -17f)
                lineTo(61f, 204f)
                horizontalLineToRelative(99f)
                arcToRelative(76.08f, 76.08f, 0f, false, false, 76f, -76f)
                arcTo(12f, 12f, 0f, false, false, 224f, 116f)
                close()
                moveToRelative(-88f, 48f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, false, -17.36f, -10.74f)
                lineToRelative(-16f, 8f)
                arcToRelative(12f, 12f, 0f, false, false, 9.36f, 22f)
                verticalLineTo(152f)
                arcTo(12f, 12f, 0f, false, false, 136f, 164f)
                close()
            }
        }.build()
        return _RepeatOnce!!
    }

@Suppress("ObjectPropertyName")
private var _RepeatOnce: ImageVector? = null
