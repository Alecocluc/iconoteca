package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowLineLeft: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(144f, 56f)
                verticalLineTo(200f)
                lineTo(72f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 120f)
                horizontalLineTo(152f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, -13.66f, -5.66f)
                lineToRelative(-72f, 72f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.32f)
                lineToRelative(72f, 72f)
                arcTo(8f, 8f, 0f, false, false, 152f, 200f)
                verticalLineTo(136f)
                horizontalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(-88f, 60.69f)
                lineTo(83.31f, 128f)
                lineTo(136f, 75.31f)
                close()
                moveTo(48f, 40f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _ArrowLineLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineLeft: ImageVector? = null
