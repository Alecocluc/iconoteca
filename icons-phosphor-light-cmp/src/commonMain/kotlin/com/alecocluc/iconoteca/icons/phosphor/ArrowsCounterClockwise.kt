package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowsCounterClockwise: ImageVector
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
                moveTo(88f, 102f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                verticalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(77.26f)
                curveTo(60.41f, 59.75f, 88.34f, 34f, 128f, 34f)
                curveToRelative(42f, 0f, 67.19f, 24.71f, 68.24f, 25.76f)
                arcToRelative(6f, 6f, 0f, false, true, -8.47f, 8.49f)
                curveTo(187.54f, 68f, 164.85f, 46f, 128f, 46f)
                curveTo(89.59f, 46f, 62.76f, 74.88f, 51.35f, 90f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                close()
                moveToRelative(128f, 52f)
                horizontalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(36.65f)
                curveToRelative(-11.41f, 15.12f, -38.24f, 44f, -76.65f, 44f)
                curveToRelative(-36.85f, 0f, -59.54f, -22f, -59.77f, -22.25f)
                arcToRelative(6f, 6f, 0f, false, false, -8.47f, 8.49f)
                curveTo(60.81f, 197.29f, 86f, 222f, 128f, 222f)
                curveToRelative(39.66f, 0f, 67.59f, -25.75f, 82f, -43.26f)
                verticalLineTo(208f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(160f)
                arcTo(6f, 6f, 0f, false, false, 216f, 154f)
                close()
            }
        }.build()
        return _ArrowsCounterClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsCounterClockwise: ImageVector? = null
