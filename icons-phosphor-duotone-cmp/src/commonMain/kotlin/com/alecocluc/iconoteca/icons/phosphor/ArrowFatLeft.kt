package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowFatLeft: ImageVector
    get() {
        if (_ArrowFatLeft != null) {
            return _ArrowFatLeft!!
        }
        _ArrowFatLeft = ImageVector.Builder(
            name = "ArrowFatLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 88f)
                verticalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(120f)
                verticalLineToRelative(48f)
                lineTo(24f, 128f)
                lineToRelative(96f, -96f)
                verticalLineTo(80f)
                horizontalLineToRelative(88f)
                arcTo(8f, 8f, 0f, false, true, 216f, 88f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 72f)
                horizontalLineTo(128f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -13.66f, -5.66f)
                lineToRelative(-96f, 96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.32f)
                lineToRelative(96f, 96f)
                arcTo(8f, 8f, 0f, false, false, 128f, 224f)
                verticalLineTo(184f)
                horizontalLineToRelative(80f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(88f)
                arcTo(16f, 16f, 0f, false, false, 208f, 72f)
                close()
                moveToRelative(0f, 96f)
                horizontalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(28.69f)
                lineTo(35.31f, 128f)
                lineTo(112f, 51.31f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(88f)
                close()
            }
        }.build()
        return _ArrowFatLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatLeft: ImageVector? = null
