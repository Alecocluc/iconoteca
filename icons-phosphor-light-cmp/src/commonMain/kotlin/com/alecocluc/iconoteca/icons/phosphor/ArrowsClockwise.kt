package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowsClockwise: ImageVector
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
                moveTo(196.24f, 187.76f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                curveTo(195.19f, 197.29f, 170f, 222f, 128f, 222f)
                curveToRelative(-39.66f, 0f, -67.59f, -25.75f, -82f, -43.26f)
                verticalLineTo(208f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(51.35f)
                curveToRelative(11.41f, 15.11f, 38.23f, 44f, 76.65f, 44f)
                curveToRelative(37.09f, 0f, 59.54f, -22f, 59.76f, -22.24f)
                arcTo(6f, 6f, 0f, false, true, 196.24f, 187.76f)
                close()
                moveTo(216f, 42f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(77.26f)
                curveTo(195.59f, 59.75f, 167.66f, 34f, 128f, 34f)
                curveTo(86f, 34f, 60.81f, 58.71f, 59.76f, 59.76f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, 8.48f)
                curveTo(68.46f, 68f, 90.91f, 46f, 128f, 46f)
                curveToRelative(38.42f, 0f, 65.24f, 28.89f, 76.65f, 44f)
                horizontalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(48f)
                arcTo(6f, 6f, 0f, false, false, 216f, 42f)
                close()
            }
        }.build()
        return _ArrowsClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsClockwise: ImageVector? = null
