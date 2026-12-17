package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowsClockwise: ImageVector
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
                moveTo(200.49f, 183.51f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 17f)
                curveToRelative(-1.13f, 1.12f, -28f, 27.51f, -72.49f, 27.51f)
                curveToRelative(-33.71f, 0f, -59.35f, -17.46f, -76f, -33.86f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(160f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(64.12f)
                curveToRelative(13.1f, 14.32f, 35.08f, 32f, 63.88f, 32f)
                curveToRelative(34.63f, 0f, 55.31f, -20.28f, 55.51f, -20.49f)
                arcTo(12f, 12f, 0f, false, true, 200.49f, 183.51f)
                close()
                moveTo(216f, 36f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineTo(61.86f)
                curveTo(187.35f, 45.46f, 161.71f, 28f, 128f, 28f)
                curveTo(83.54f, 28f, 56.64f, 54.39f, 55.51f, 55.51f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                curveTo(72.69f, 72.28f, 93.37f, 52f, 128f, 52f)
                curveToRelative(28.8f, 0f, 50.78f, 17.68f, 63.88f, 32f)
                horizontalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 216f, 36f)
                close()
            }
        }.build()
        return _ArrowsClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsClockwise: ImageVector? = null
