package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Stool: ImageVector
    get() {
        if (_Stool != null) {
            return _Stool!!
        }
        _Stool = ImageVector.Builder(
            name = "Stool",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(198f, 64f)
                verticalLineTo(40f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(72f)
                arcTo(14f, 14f, 0f, false, false, 58f, 40f)
                verticalLineTo(64f)
                arcTo(14f, 14f, 0f, false, false, 72f, 78f)
                horizontalLineToRelative(9f)
                lineTo(58.07f, 223.06f)
                arcToRelative(6f, 6f, 0f, false, false, 5f, 6.87f)
                arcToRelative(6f, 6f, 0f, false, false, 6.86f, -5f)
                lineTo(78f, 174f)
                horizontalLineTo(178f)
                lineToRelative(8f, 50.93f)
                arcToRelative(6f, 6f, 0f, true, false, 11.86f, -1.87f)
                lineTo(175f, 78f)
                horizontalLineToRelative(9f)
                arcTo(14f, 14f, 0f, false, false, 198f, 64f)
                close()
                moveTo(70f, 64f)
                verticalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(184f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(64f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(72f)
                arcTo(2f, 2f, 0f, false, true, 70f, 64f)
                close()
                moveToRelative(106.14f, 98f)
                horizontalLineTo(79.86f)
                lineTo(93.13f, 78f)
                horizontalLineToRelative(69.74f)
                close()
            }
        }.build()
        return _Stool!!
    }

@Suppress("ObjectPropertyName")
private var _Stool: ImageVector? = null
