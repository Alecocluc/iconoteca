package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowFatLinesDown: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 136f)
                lineToRelative(-96f, 96f)
                lineTo(32f, 136f)
                horizontalLineTo(80f)
                verticalLineTo(104f)
                horizontalLineToRelative(96f)
                verticalLineToRelative(32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(231.39f, 132.94f)
                arcTo(8f, 8f, 0f, false, false, 224f, 128f)
                horizontalLineTo(184f)
                verticalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(24f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                lineToRelative(96f, 96f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(96f, -96f)
                arcTo(8f, 8f, 0f, false, false, 231.39f, 132.94f)
                close()
                moveTo(128f, 220.69f)
                lineTo(51.31f, 144f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(112f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(28.69f)
                close()
                moveTo(72f, 40f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(80f)
                arcTo(8f, 8f, 0f, false, true, 72f, 40f)
                close()
                moveToRelative(0f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(80f)
                arcTo(8f, 8f, 0f, false, true, 72f, 72f)
                close()
            }
        }.build()
        return _ArrowFatLinesDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatLinesDown: ImageVector? = null
