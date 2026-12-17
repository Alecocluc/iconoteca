package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowClockwise: ImageVector
    get() {
        if (_ArrowClockwise != null) {
            return _ArrowClockwise!!
        }
        _ArrowClockwise = ImageVector.Builder(
            name = "ArrowClockwise",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 56f)
                verticalLineToRelative(48f)
                horizontalLineTo(184f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.06f, 48.57f)
                arcToRelative(8f, 8f, 0f, false, false, -8.72f, 1.73f)
                lineTo(206.68f, 70f)
                lineTo(195.75f, 60f)
                arcToRelative(96f, 96f, 0f, true, false, -69.07f, 164f)
                horizontalLineTo(128f)
                arcToRelative(95.44f, 95.44f, 0f, false, false, 65.88f, -26.19f)
                arcToRelative(8f, 8f, 0f, false, false, -11f, -11.63f)
                arcTo(80f, 80f, 0f, true, true, 184.56f, 71.4f)
                lineToRelative(0.25f, 0.24f)
                lineToRelative(10.55f, 9.65f)
                lineToRelative(-17f, 17f)
                arcTo(8f, 8f, 0f, false, false, 184f, 112f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(56f)
                arcTo(8f, 8f, 0f, false, false, 235.06f, 48.57f)
                close()
                moveTo(224f, 96f)
                horizontalLineTo(203.31f)
                lineTo(224f, 75.28f)
                close()
            }
        }.build()
        return _ArrowClockwise!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowClockwise: ImageVector? = null
