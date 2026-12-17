package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.PencilSimpleSlash: ImageVector
    get() {
        if (_PencilSimpleSlash != null) {
            return _PencilSimpleSlash!!
        }
        _PencilSimpleSlash = ImageVector.Builder(
            name = "PencilSimpleSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.93f, 210.62f)
                arcToRelative(8f, 8f, 0f, true, true, -11.84f, 10.76f)
                lineTo(154.4f, 168.92f)
                lineTo(104f, 219.31f)
                arcTo(15.86f, 15.86f, 0f, false, true, 92.69f, 224f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(163.31f)
                arcTo(15.89f, 15.89f, 0f, false, true, 36.68f, 152f)
                lineToRelative(53.6f, -53.6f)
                lineToRelative(-48.2f, -53f)
                arcTo(8f, 8f, 0f, true, true, 53.92f, 34.62f)
                close()
                moveTo(227.32f, 96f)
                lineTo(183f, 140.34f)
                arcToRelative(8f, 8f, 0f, false, true, -5.66f, 2.34f)
                horizontalLineToRelative(-0.19f)
                arcToRelative(8f, 8f, 0f, false, true, -5.73f, -2.62f)
                lineTo(118.07f, 81.4f)
                arcToRelative(8f, 8f, 0f, false, true, 0.26f, -11f)
                lineTo(160f, 28.69f)
                arcToRelative(16f, 16f, 0f, false, true, 22.63f, 0f)
                lineToRelative(44.69f, 44.68f)
                arcTo(16f, 16f, 0f, false, true, 227.32f, 96f)
                close()
                moveTo(216f, 84.69f)
                lineTo(171.32f, 40f)
                lineToRelative(-24f, 24f)
                lineTo(192f, 108.69f)
                close()
            }
        }.build()
        return _PencilSimpleSlash!!
    }

@Suppress("ObjectPropertyName")
private var _PencilSimpleSlash: ImageVector? = null
