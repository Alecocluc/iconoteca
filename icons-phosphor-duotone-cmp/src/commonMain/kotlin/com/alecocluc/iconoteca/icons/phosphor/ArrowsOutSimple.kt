package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowsOutSimple: ImageVector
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
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveToRelative(-8f, 36.69f)
                lineTo(179.31f, 56f)
                horizontalLineTo(200f)
                close()
                moveToRelative(-93.66f, 61.65f)
                lineTo(72f, 172.69f)
                lineTo(53.66f, 154.34f)
                arcTo(8f, 8f, 0f, false, false, 40f, 160f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -13.66f)
                lineTo(83.31f, 184f)
                lineToRelative(34.35f, -34.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                close()
                moveTo(56f, 200f)
                verticalLineTo(179.31f)
                lineTo(76.69f, 200f)
                close()
            }
        }.build()
        return _ArrowsOutSimple!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsOutSimple: ImageVector? = null
