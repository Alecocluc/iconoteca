package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowSquareOut: ImageVector
    get() {
        if (_ArrowSquareOut != null) {
            return _ArrowSquareOut!!
        }
        _ArrowSquareOut = ImageVector.Builder(
            name = "ArrowSquareOut",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(184f, 80f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(176f)
                arcTo(8f, 8f, 0f, false, true, 184f, 80f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 104f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(59.32f)
                lineToRelative(-66.33f, 66.34f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(196.68f, 48f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                close()
                moveToRelative(-40f, 24f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(72f)
                horizontalLineTo(48f)
                verticalLineTo(80f)
                horizontalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 80f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(176f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(136f)
                arcTo(8f, 8f, 0f, false, false, 184f, 128f)
                close()
            }
        }.build()
        return _ArrowSquareOut!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSquareOut: ImageVector? = null
