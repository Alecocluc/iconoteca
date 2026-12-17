package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowElbowRight: ImageVector
    get() {
        if (_ArrowElbowRight != null) {
            return _ArrowElbowRight!!
        }
        _ArrowElbowRight = ImageVector.Builder(
            name = "ArrowElbowRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 80f)
                verticalLineToRelative(72f)
                lineTo(160f, 80f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 72f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                lineTo(184.69f, 116f)
                lineTo(120f, 180.69f)
                lineTo(29.66f, 90.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineToRelative(96f, 96f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineTo(196f, 127.31f)
                lineToRelative(30.34f, 30.35f)
                arcTo(8f, 8f, 0f, false, false, 240f, 152f)
                verticalLineTo(80f)
                arcTo(8f, 8f, 0f, false, false, 232f, 72f)
                close()
                moveToRelative(-8f, 60.69f)
                lineTo(179.31f, 88f)
                horizontalLineTo(224f)
                close()
            }
        }.build()
        return _ArrowElbowRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowRight: ImageVector? = null
