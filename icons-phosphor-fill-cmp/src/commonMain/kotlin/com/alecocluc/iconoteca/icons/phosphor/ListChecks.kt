package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ListChecks: ImageVector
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
            ) {
                moveTo(93.66f, 106.34f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 11.32f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-16f, -16f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(56f, 132.69f)
                lineToRelative(26.34f, -26.35f)
                arcTo(8f, 8f, 0f, false, true, 93.66f, 106.34f)
                close()
                moveToRelative(-11.32f, -64f)
                lineTo(56f, 68.69f)
                lineTo(45.66f, 58.34f)
                arcTo(8f, 8f, 0f, false, false, 34.34f, 69.66f)
                lineToRelative(16f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(32f, -32f)
                arcTo(8f, 8f, 0f, false, false, 82.34f, 42.34f)
                close()
                moveToRelative(0f, 128f)
                lineTo(56f, 196.69f)
                lineTo(45.66f, 186.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineToRelative(16f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(32f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                close()
                moveTo(216f, 48f)
                horizontalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(56f)
                arcTo(8f, 8f, 0f, false, false, 216f, 48f)
                close()
                moveToRelative(0f, 128f)
                horizontalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(184f)
                arcTo(8f, 8f, 0f, false, false, 216f, 176f)
                close()
                moveToRelative(0f, -64f)
                horizontalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(120f)
                arcTo(8f, 8f, 0f, false, false, 216f, 112f)
                close()
            }
        }.build()
        return _ListChecks!!
    }

@Suppress("ObjectPropertyName")
private var _ListChecks: ImageVector? = null
