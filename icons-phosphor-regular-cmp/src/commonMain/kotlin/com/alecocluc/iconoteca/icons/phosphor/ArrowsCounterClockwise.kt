package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowsCounterClockwise: ImageVector
    get() {
        if (_ArrowsCounterClockwise != null) {
            return _ArrowsCounterClockwise!!
        }
        _ArrowsCounterClockwise = ImageVector.Builder(
            name = "ArrowsCounterClockwise",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(88f, 104f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(71.85f)
                curveTo(63.47f, 54.4f, 90.61f, 32f, 128f, 32f)
                curveToRelative(42.82f, 0f, 68.58f, 25.27f, 69.66f, 26.34f)
                arcToRelative(8f, 8f, 0f, false, true, -11.3f, 11.34f)
                curveTo(186.09f, 69.41f, 163.92f, 48f, 128f, 48f)
                curveTo(93f, 48f, 67.77f, 72.65f, 55.44f, 88f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveToRelative(128f, 48f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(32.56f)
                curveTo(188.23f, 183.35f, 163f, 208f, 128f, 208f)
                curveToRelative(-35.92f, 0f, -58.09f, -21.41f, -58.36f, -21.68f)
                arcToRelative(8f, 8f, 0f, false, false, -11.3f, 11.34f)
                curveTo(59.42f, 198.73f, 85.18f, 224f, 128f, 224f)
                curveToRelative(37.39f, 0f, 64.53f, -22.4f, 80f, -39.85f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(160f)
                arcTo(8f, 8f, 0f, false, false, 216f, 152f)
                close()
            }
        }.build()
        return _ArrowsCounterClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsCounterClockwise: ImageVector? = null
