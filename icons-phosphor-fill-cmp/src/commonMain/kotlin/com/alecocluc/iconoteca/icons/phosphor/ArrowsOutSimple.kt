package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowsOutSimple: ImageVector
    get() {
        if (_ArrowsOutSimple != null) {
            return _ArrowsOutSimple!!
        }
        _ArrowsOutSimple = ImageVector.Builder(
            name = "ArrowsOutSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(117.66f, 138.34f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 11.32f)
                lineTo(83.31f, 184f)
                lineToRelative(18.35f, 18.34f)
                arcTo(8f, 8f, 0f, false, true, 96f, 216f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, true, 13.66f, -5.66f)
                lineTo(72f, 172.69f)
                lineToRelative(34.34f, -34.35f)
                arcTo(8f, 8f, 0f, false, true, 117.66f, 138.34f)
                close()
                moveTo(208f, 40f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                lineTo(172.69f, 72f)
                lineToRelative(-34.35f, 34.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineTo(184f, 83.31f)
                lineToRelative(18.34f, 18.35f)
                arcTo(8f, 8f, 0f, false, false, 216f, 96f)
                verticalLineTo(48f)
                arcTo(8f, 8f, 0f, false, false, 208f, 40f)
                close()
            }
        }.build()
        return _ArrowsOutSimple!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsOutSimple: ImageVector? = null
