package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Van: ImageVector
    get() {
        if (_Van != null) {
            return _Van!!
        }
        _Van = ImageVector.Builder(
            name = "Van",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(252.55f, 116.09f)
                lineTo(207f, 63f)
                arcToRelative(14f, 14f, 0f, false, false, -10.74f, -5f)
                horizontalLineTo(32f)
                arcTo(14f, 14f, 0f, false, false, 18f, 72f)
                verticalLineTo(184f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(50.6f)
                arcToRelative(30f, 30f, 0f, false, false, 58.8f, 0f)
                horizontalLineToRelative(53.2f)
                arcToRelative(30f, 30f, 0f, false, false, 58.8f, 0f)
                horizontalLineTo(240f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(120f)
                arcTo(6f, 6f, 0f, false, false, 252.55f, 116.09f)
                close()
                moveToRelative(-54.7f, -45.32f)
                lineTo(234.94f, 114f)
                horizontalLineTo(174f)
                verticalLineTo(70f)
                horizontalLineToRelative(22.26f)
                arcTo(2f, 2f, 0f, false, true, 197.85f, 70.77f)
                close()
                moveTo(102f, 114f)
                verticalLineTo(70f)
                horizontalLineToRelative(60f)
                verticalLineToRelative(44f)
                close()
                moveTo(32f, 70f)
                horizontalLineTo(90f)
                verticalLineToRelative(44f)
                horizontalLineTo(30f)
                verticalLineTo(72f)
                arcTo(2f, 2f, 0f, false, true, 32f, 70f)
                close()
                moveTo(80f, 210f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 80f, 210f)
                close()
                moveToRelative(112f, 0f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 192f, 210f)
                close()
                moveToRelative(48f, -24f)
                horizontalLineTo(221.4f)
                arcToRelative(30f, 30f, 0f, false, false, -58.8f, 0f)
                horizontalLineTo(109.4f)
                arcToRelative(30f, 30f, 0f, false, false, -58.8f, 0f)
                horizontalLineTo(32f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(126f)
                horizontalLineTo(242f)
                verticalLineToRelative(58f)
                arcTo(2f, 2f, 0f, false, true, 240f, 186f)
                close()
            }
        }.build()
        return _Van!!
    }

@Suppress("ObjectPropertyName")
private var _Van: ImageVector? = null
