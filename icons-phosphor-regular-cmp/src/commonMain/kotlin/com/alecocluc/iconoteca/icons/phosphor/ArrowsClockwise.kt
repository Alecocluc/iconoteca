package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowsClockwise: ImageVector
    get() {
        if (_ArrowsClockwise != null) {
            return _ArrowsClockwise!!
        }
        _ArrowsClockwise = ImageVector.Builder(
            name = "ArrowsClockwise",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(197.67f, 186.37f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 11.29f)
                curveTo(196.58f, 198.73f, 170.82f, 224f, 128f, 224f)
                curveToRelative(-37.39f, 0f, -64.53f, -22.4f, -80f, -39.85f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(55.44f)
                curveTo(67.76f, 183.35f, 93f, 208f, 128f, 208f)
                curveToRelative(36f, 0f, 58.14f, -21.46f, 58.36f, -21.68f)
                arcTo(8f, 8f, 0f, false, true, 197.67f, 186.37f)
                close()
                moveTo(216f, 40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(71.85f)
                curveTo(192.53f, 54.4f, 165.39f, 32f, 128f, 32f)
                curveTo(85.18f, 32f, 59.42f, 57.27f, 58.34f, 58.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.3f, 11.34f)
                curveTo(69.86f, 69.46f, 92f, 48f, 128f, 48f)
                curveToRelative(35f, 0f, 60.24f, 24.65f, 72.56f, 40f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(48f)
                arcTo(8f, 8f, 0f, false, false, 216f, 40f)
                close()
            }
        }.build()
        return _ArrowsClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsClockwise: ImageVector? = null
