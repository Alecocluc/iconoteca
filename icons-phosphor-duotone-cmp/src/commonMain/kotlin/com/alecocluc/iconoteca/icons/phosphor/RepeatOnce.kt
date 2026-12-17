package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.RepeatOnce: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 64f)
                verticalLineToRelative(64f)
                arcToRelative(64f, 64f, 0f, false, true, -64f, 64f)
                horizontalLineTo(32f)
                verticalLineTo(128f)
                arcTo(64f, 64f, 0f, false, true, 96f, 64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 128f)
                arcTo(72.08f, 72.08f, 0f, false, true, 96f, 56f)
                horizontalLineTo(204.69f)
                lineTo(194.34f, 45.66f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineToRelative(24f, 24f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 11.32f)
                lineToRelative(-24f, 24f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(204.69f, 72f)
                horizontalLineTo(96f)
                arcToRelative(56.06f, 56.06f, 0f, false, false, -56f, 56f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(200f, -8f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                arcToRelative(56.06f, 56.06f, 0f, false, true, -56f, 56f)
                horizontalLineTo(51.31f)
                lineToRelative(10.35f, -10.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                lineToRelative(-24f, 24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.32f)
                lineToRelative(24f, 24f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                lineTo(51.31f, 200f)
                horizontalLineTo(160f)
                arcToRelative(72.08f, 72.08f, 0f, false, false, 72f, -72f)
                arcTo(8f, 8f, 0f, false, false, 224f, 120f)
                close()
                moveToRelative(-88f, 40f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, false, -11.58f, -7.16f)
                lineToRelative(-16f, 8f)
                arcToRelative(8f, 8f, 0f, true, false, 7.16f, 14.31f)
                lineToRelative(4.42f, -2.21f)
                verticalLineTo(152f)
                arcTo(8f, 8f, 0f, false, false, 136f, 160f)
                close()
            }
        }.build()
        return _RepeatOnce!!
    }

@Suppress("ObjectPropertyName")
private var _RepeatOnce: ImageVector? = null
