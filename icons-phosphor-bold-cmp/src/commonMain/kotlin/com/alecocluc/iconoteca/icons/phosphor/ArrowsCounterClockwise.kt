package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowsCounterClockwise: ImageVector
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
                moveTo(88f, 108f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, true, 28f, 96f)
                verticalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(61.86f)
                curveTo(68.65f, 45.46f, 94.29f, 28f, 128f, 28f)
                curveToRelative(44.46f, 0f, 71.36f, 26.39f, 72.49f, 27.51f)
                arcToRelative(12f, 12f, 0f, false, true, -16.94f, 17f)
                curveTo(183.11f, 72.09f, 162f, 52f, 128f, 52f)
                curveTo(99f, 52f, 77.06f, 69.68f, 64f, 84f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                close()
                moveToRelative(128f, 40f)
                horizontalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(24f)
                curveToRelative(-13f, 14.32f, -35f, 32f, -64f, 32f)
                curveToRelative(-34f, 0f, -55.11f, -20.09f, -55.55f, -20.52f)
                arcToRelative(12f, 12f, 0f, false, false, -16.94f, 17f)
                curveTo(56.64f, 201.61f, 83.54f, 228f, 128f, 228f)
                curveToRelative(33.71f, 0f, 59.35f, -17.46f, 76f, -33.86f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(160f)
                arcTo(12f, 12f, 0f, false, false, 216f, 148f)
                close()
            }
        }.build()
        return _ArrowsCounterClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsCounterClockwise: ImageVector? = null
