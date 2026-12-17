package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowFatDown: ImageVector
    get() {
        if (_ArrowFatDown != null) {
            return _ArrowFatDown!!
        }
        _ArrowFatDown = ImageVector.Builder(
            name = "ArrowFatDown",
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
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(88f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(231.39f, 132.94f)
                arcTo(8f, 8f, 0f, false, false, 224f, 128f)
                horizontalLineTo(184f)
                verticalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(88f)
                arcTo(16f, 16f, 0f, false, false, 72f, 48f)
                verticalLineToRelative(80f)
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
                verticalLineTo(48f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(28.69f)
                close()
            }
        }.build()
        return _ArrowFatDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatDown: ImageVector? = null
