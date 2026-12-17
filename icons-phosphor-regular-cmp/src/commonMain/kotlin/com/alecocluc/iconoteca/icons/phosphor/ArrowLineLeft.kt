package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowLineLeft: ImageVector
    get() {
        if (_ArrowLineLeft != null) {
            return _ArrowLineLeft!!
        }
        _ArrowLineLeft = ImageVector.Builder(
            name = "ArrowLineLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 128f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(91.31f)
                lineToRelative(58.35f, 58.34f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineToRelative(-72f, -72f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineToRelative(72f, -72f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineTo(91.31f, 120f)
                horizontalLineTo(224f)
                arcTo(8f, 8f, 0f, false, true, 232f, 128f)
                close()
                moveTo(40f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(40f)
                arcTo(8f, 8f, 0f, false, false, 40f, 32f)
                close()
            }
        }.build()
        return _ArrowLineLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineLeft: ImageVector? = null
