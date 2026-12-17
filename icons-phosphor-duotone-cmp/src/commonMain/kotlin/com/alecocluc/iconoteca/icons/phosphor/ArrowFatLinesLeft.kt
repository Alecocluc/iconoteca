package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowFatLinesLeft: ImageVector
    get() {
        if (_ArrowFatLinesLeft != null) {
            return _ArrowFatLinesLeft!!
        }
        _ArrowFatLinesLeft = ImageVector.Builder(
            name = "ArrowFatLinesLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(152f, 80f)
                verticalLineToRelative(96f)
                horizontalLineTo(120f)
                verticalLineToRelative(48f)
                lineTo(24f, 128f)
                lineToRelative(96f, -96f)
                verticalLineTo(80f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152f, 72f)
                horizontalLineTo(128f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -13.66f, -5.66f)
                lineToRelative(-96f, 96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.32f)
                lineToRelative(96f, 96f)
                arcTo(8f, 8f, 0f, false, false, 128f, 224f)
                verticalLineTo(184f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(80f)
                arcTo(8f, 8f, 0f, false, false, 152f, 72f)
                close()
                moveToRelative(-8f, 96f)
                horizontalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(28.69f)
                lineTo(35.31f, 128f)
                lineTo(112f, 51.31f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(24f)
                close()
                moveToRelative(80f, -88f)
                verticalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(-32f, 0f)
                verticalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _ArrowFatLinesLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatLinesLeft: ImageVector? = null
