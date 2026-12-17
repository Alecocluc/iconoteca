package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowsOutSimple: ImageVector
    get() {
        if (_ArrowsOutSimple != null) {
            return _ArrowsOutSimple!!
        }
        _ArrowsOutSimple = ImageVector.Builder(
            name = "ArrowsOutSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 48f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(67.31f)
                lineToRelative(-50.34f, 50.35f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(188.69f, 56f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(48f)
                arcTo(8f, 8f, 0f, false, true, 216f, 48f)
                close()
                moveTo(106.34f, 138.34f)
                lineTo(56f, 188.69f)
                verticalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(67.31f)
                lineToRelative(50.35f, -50.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                close()
            }
        }.build()
        return _ArrowsOutSimple!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsOutSimple: ImageVector? = null
