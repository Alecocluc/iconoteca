package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.MathOperations: ImageVector
    get() {
        if (_MathOperations != null) {
            return _MathOperations!!
        }
        _MathOperations = ImageVector.Builder(
            name = "MathOperations",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 48f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(208f)
                arcTo(8f, 8f, 0f, false, true, 216f, 48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(112f, 72f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(64f)
                arcTo(8f, 8f, 0f, false, true, 112f, 72f)
                close()
                moveToRelative(-8f, 104f)
                horizontalLineTo(80f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(24f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(64f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(192f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(48f, 0f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveToRelative(64f, 16f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(-61.66f, -90.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineTo(184f, 83.31f)
                lineToRelative(18.34f, 18.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                lineTo(195.31f, 72f)
                lineToRelative(18.35f, -18.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                lineTo(184f, 60.69f)
                lineTo(165.66f, 42.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineTo(172.69f, 72f)
                lineTo(154.34f, 90.34f)
                arcTo(8f, 8f, 0f, false, false, 154.34f, 101.66f)
                close()
            }
        }.build()
        return _MathOperations!!
    }

@Suppress("ObjectPropertyName")
private var _MathOperations: ImageVector? = null
