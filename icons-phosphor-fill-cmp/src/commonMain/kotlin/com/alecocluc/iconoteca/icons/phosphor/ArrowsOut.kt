package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowsOut: ImageVector
    get() {
        if (_ArrowsOut != null) {
            return _ArrowsOut!!
        }
        _ArrowsOut = ImageVector.Builder(
            name = "ArrowsOut",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(109.66f, 146.34f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 11.32f)
                lineTo(83.31f, 184f)
                lineToRelative(18.35f, 18.34f)
                arcTo(8f, 8f, 0f, false, true, 96f, 216f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, true, 13.66f, -5.66f)
                lineTo(72f, 172.69f)
                lineToRelative(26.34f, -26.35f)
                arcTo(8f, 8f, 0f, false, true, 109.66f, 146.34f)
                close()
                moveTo(83.31f, 72f)
                lineToRelative(18.35f, -18.34f)
                arcTo(8f, 8f, 0f, false, false, 96f, 40f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 13.66f, 5.66f)
                lineTo(72f, 83.31f)
                lineToRelative(26.34f, 26.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                close()
                moveTo(208f, 40f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                lineTo(172.69f, 72f)
                lineTo(146.34f, 98.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineTo(184f, 83.31f)
                lineToRelative(18.34f, 18.35f)
                arcTo(8f, 8f, 0f, false, false, 216f, 96f)
                verticalLineTo(48f)
                arcTo(8f, 8f, 0f, false, false, 208f, 40f)
                close()
                moveToRelative(3.06f, 112.61f)
                arcToRelative(8f, 8f, 0f, false, false, -8.72f, 1.73f)
                lineTo(184f, 172.69f)
                lineToRelative(-26.34f, -26.35f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineTo(172.69f, 184f)
                lineToRelative(-18.35f, 18.34f)
                arcTo(8f, 8f, 0f, false, false, 160f, 216f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(160f)
                arcTo(8f, 8f, 0f, false, false, 211.06f, 152.61f)
                close()
            }
        }.build()
        return _ArrowsOut!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsOut: ImageVector? = null
