package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Radio: ImageVector
    get() {
        if (_Radio != null) {
            return _Radio!!
        }
        _Radio = ImageVector.Builder(
            name = "Radio",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 180f)
                arcToRelative(36f, 36f, 0f, true, false, -36f, -36f)
                arcTo(36f, 36f, 0f, false, false, 160f, 180f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 160f, 132f)
                close()
                moveToRelative(56f, -64f)
                horizontalLineTo(113.76f)
                lineToRelative(81.69f, -24.5f)
                arcToRelative(12f, 12f, 0f, false, false, -6.9f, -23f)
                lineToRelative(-160f, 48f)
                arcTo(12f, 12f, 0f, false, false, 20f, 80f)
                verticalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(88f)
                arcTo(20f, 20f, 0f, false, false, 216f, 68f)
                close()
                moveToRelative(-4f, 128f)
                horizontalLineTo(44f)
                verticalLineTo(92f)
                horizontalLineTo(212f)
                close()
                moveTo(60f, 124f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(72f)
                arcTo(12f, 12f, 0f, false, true, 60f, 124f)
                close()
                moveToRelative(0f, 40f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(72f)
                arcTo(12f, 12f, 0f, false, true, 60f, 164f)
                close()
            }
        }.build()
        return _Radio!!
    }

@Suppress("ObjectPropertyName")
private var _Radio: ImageVector? = null
