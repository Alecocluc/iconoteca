package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowFatLinesDown: ImageVector
    get() {
        if (_ArrowFatLinesDown != null) {
            return _ArrowFatLinesDown!!
        }
        _ArrowFatLinesDown = ImageVector.Builder(
            name = "ArrowFatLinesDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.09f, 131.41f)
                arcTo(12f, 12f, 0f, false, false, 224f, 124f)
                horizontalLineTo(188f)
                verticalLineToRelative(-4f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(4f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, -8.49f, 20.49f)
                lineToRelative(96f, 96f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineToRelative(96f, -96f)
                arcTo(12f, 12f, 0f, false, false, 235.09f, 131.41f)
                close()
                moveTo(128f, 215f)
                lineTo(61f, 148f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(19f)
                close()
                moveTo(68f, 40f)
                arcTo(12f, 12f, 0f, false, true, 80f, 28f)
                horizontalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(80f)
                arcTo(12f, 12f, 0f, false, true, 68f, 40f)
                close()
                moveToRelative(0f, 40f)
                arcTo(12f, 12f, 0f, false, true, 80f, 68f)
                horizontalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(80f)
                arcTo(12f, 12f, 0f, false, true, 68f, 80f)
                close()
            }
        }.build()
        return _ArrowFatLinesDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatLinesDown: ImageVector? = null
