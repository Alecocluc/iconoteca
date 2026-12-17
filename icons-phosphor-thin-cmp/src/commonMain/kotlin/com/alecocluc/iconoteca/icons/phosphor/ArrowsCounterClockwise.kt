package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowsCounterClockwise: ImageVector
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
                moveTo(88f, 100f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineTo(83.07f)
                arcToRelative(146.39f, 146.39f, 0f, false, true, 16.27f, -18f)
                curveTo(80.65f, 46.05f, 104.07f, 36f, 128f, 36f)
                curveToRelative(41.18f, 0f, 65.8f, 24.14f, 66.83f, 25.17f)
                arcToRelative(4f, 4f, 0f, true, true, -5.66f, 5.66f)
                curveTo(188.75f, 66.41f, 165.58f, 44f, 128f, 44f)
                curveTo(85.8f, 44f, 57.38f, 77.94f, 47.41f, 92f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                close()
                moveToRelative(128f, 56f)
                horizontalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(40.59f)
                curveToRelative(-10f, 14.06f, -38.39f, 48f, -80.59f, 48f)
                curveToRelative(-37.58f, 0f, -60.75f, -22.41f, -61.17f, -22.83f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                curveToRelative(1f, 1f, 25.65f, 25.17f, 66.83f, 25.17f)
                curveToRelative(23.93f, 0f, 47.35f, -10.05f, 67.73f, -29.08f)
                arcToRelative(146.39f, 146.39f, 0f, false, false, 16.27f, -18f)
                verticalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(160f)
                arcTo(4f, 4f, 0f, false, false, 216f, 156f)
                close()
            }
        }.build()
        return _ArrowsCounterClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsCounterClockwise: ImageVector? = null
