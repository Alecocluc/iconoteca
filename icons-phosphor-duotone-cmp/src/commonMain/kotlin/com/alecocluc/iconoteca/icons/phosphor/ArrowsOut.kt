package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowsOut: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 48f)
                verticalLineTo(96f)
                lineTo(160f, 48f)
                close()
                moveTo(48f, 208f)
                horizontalLineTo(96f)
                lineTo(48f, 160f)
                close()
                moveToRelative(160f, 0f)
                verticalLineTo(160f)
                lineToRelative(-48f, 48f)
                close()
                moveTo(48f, 96f)
                lineTo(96f, 48f)
                horizontalLineTo(48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(98.34f, 146.34f)
                lineTo(72f, 172.69f)
                lineTo(53.66f, 154.34f)
                arcTo(8f, 8f, 0f, false, false, 40f, 160f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -13.66f)
                lineTo(83.31f, 184f)
                lineToRelative(26.35f, -26.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                close()
                moveTo(56f, 200f)
                verticalLineTo(179.31f)
                lineTo(76.69f, 200f)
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
                moveTo(56f, 76.69f)
                verticalLineTo(56f)
                horizontalLineTo(76.69f)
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
                moveToRelative(-8f, 36.69f)
                lineTo(179.31f, 56f)
                horizontalLineTo(200f)
                close()
                moveToRelative(11.06f, 75.92f)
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
                moveTo(200f, 200f)
                horizontalLineTo(179.31f)
                lineTo(200f, 179.31f)
                close()
            }
        }.build()
        return _ArrowsOut!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsOut: ImageVector? = null
