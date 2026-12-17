package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowsClockwise: ImageVector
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
                moveTo(194.83f, 189.18f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.65f)
                curveToRelative(-1f, 1f, -25.65f, 25.17f, -66.83f, 25.17f)
                curveToRelative(-23.93f, 0f, -47.35f, -10.05f, -67.73f, -29.08f)
                arcToRelative(146.39f, 146.39f, 0f, false, true, -16.27f, -18f)
                verticalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(47.41f)
                curveToRelative(10f, 14.06f, 38.39f, 48f, 80.59f, 48f)
                curveToRelative(37.75f, 0f, 60.95f, -22.6f, 61.18f, -22.83f)
                arcTo(4f, 4f, 0f, false, true, 194.83f, 189.18f)
                close()
                moveTo(216f, 44f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(83.07f)
                arcToRelative(146.39f, 146.39f, 0f, false, false, -16.27f, -18f)
                curveTo(175.35f, 46.05f, 151.93f, 36f, 128f, 36f)
                curveTo(86.82f, 36f, 62.2f, 60.14f, 61.17f, 61.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.65f, 5.66f)
                curveTo(67.05f, 66.6f, 90.25f, 44f, 128f, 44f)
                curveToRelative(42.2f, 0f, 70.63f, 33.94f, 80.59f, 48f)
                horizontalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(48f)
                arcTo(4f, 4f, 0f, false, false, 216f, 44f)
                close()
            }
        }.build()
        return _ArrowsClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsClockwise: ImageVector? = null
