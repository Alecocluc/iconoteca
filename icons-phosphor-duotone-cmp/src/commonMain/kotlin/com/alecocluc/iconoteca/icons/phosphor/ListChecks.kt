package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ListChecks: ImageVector
    get() {
        if (_ListChecks != null) {
            return _ListChecks!!
        }
        _ListChecks = ImageVector.Builder(
            name = "ListChecks",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 64f)
                verticalLineTo(192f)
                horizontalLineTo(128f)
                verticalLineTo(64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 128f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(88f)
                arcTo(8f, 8f, 0f, false, true, 224f, 128f)
                close()
                moveTo(128f, 72f)
                horizontalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveToRelative(88f, 112f)
                horizontalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(82.34f, 42.34f)
                lineTo(56f, 68.69f)
                lineTo(45.66f, 58.34f)
                arcTo(8f, 8f, 0f, false, false, 34.34f, 69.66f)
                lineToRelative(16f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(32f, -32f)
                arcTo(8f, 8f, 0f, false, false, 82.34f, 42.34f)
                close()
                moveToRelative(0f, 64f)
                lineTo(56f, 132.69f)
                lineTo(45.66f, 122.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineToRelative(16f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(32f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                close()
                moveToRelative(0f, 64f)
                lineTo(56f, 196.69f)
                lineTo(45.66f, 186.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineToRelative(16f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(32f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                close()
            }
        }.build()
        return _ListChecks!!
    }

@Suppress("ObjectPropertyName")
private var _ListChecks: ImageVector? = null
