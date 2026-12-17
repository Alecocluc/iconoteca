package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Terminal: ImageVector
    get() {
        if (_Terminal != null) {
            return _Terminal!!
        }
        _Terminal = ImageVector.Builder(
            name = "Terminal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 72f)
                verticalLineTo(192f)
                horizontalLineTo(40f)
                verticalLineTo(64f)
                horizontalLineTo(208f)
                arcTo(8f, 8f, 0f, false, true, 216f, 72f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(117.31f, 134f)
                lineToRelative(-72f, 64f)
                arcToRelative(8f, 8f, 0f, true, true, -10.63f, -12f)
                lineTo(100f, 128f)
                lineTo(34.69f, 70f)
                arcTo(8f, 8f, 0f, true, true, 45.32f, 58f)
                lineToRelative(72f, 64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 12f)
                close()
                moveTo(216f, 184f)
                horizontalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
            }
        }.build()
        return _Terminal!!
    }

@Suppress("ObjectPropertyName")
private var _Terminal: ImageVector? = null
