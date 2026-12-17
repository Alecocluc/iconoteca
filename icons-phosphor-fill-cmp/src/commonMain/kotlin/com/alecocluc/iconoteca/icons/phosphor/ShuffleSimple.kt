package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ShuffleSimple: ImageVector
    get() {
        if (_ShuffleSimple != null) {
            return _ShuffleSimple!!
        }
        _ShuffleSimple = ImageVector.Builder(
            name = "ShuffleSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 48f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, -13.66f, 5.66f)
                lineTo(188f, 79.31f)
                lineTo(156.28f, 111f)
                arcTo(8f, 8f, 0f, false, true, 145f, 99.72f)
                lineTo(176.69f, 68f)
                lineTo(162.34f, 53.66f)
                arcTo(8f, 8f, 0f, false, true, 168f, 40f)
                horizontalLineToRelative(40f)
                arcTo(8f, 8f, 0f, false, true, 216f, 48f)
                close()
                moveToRelative(-4.94f, 112.61f)
                arcToRelative(8f, 8f, 0f, false, false, -8.72f, 1.73f)
                lineTo(188f, 176.69f)
                lineTo(53.66f, 42.34f)
                arcTo(8f, 8f, 0f, false, false, 42.34f, 53.66f)
                lineTo(176.69f, 188f)
                lineToRelative(-14.35f, 14.34f)
                arcTo(8f, 8f, 0f, false, false, 168f, 216f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(168f)
                arcTo(8f, 8f, 0f, false, false, 211.06f, 160.61f)
                close()
                moveTo(99.72f, 145f)
                lineTo(42.34f, 202.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineTo(111f, 156.28f)
                arcTo(8f, 8f, 0f, false, false, 99.72f, 145f)
                close()
            }
        }.build()
        return _ShuffleSimple!!
    }

@Suppress("ObjectPropertyName")
private var _ShuffleSimple: ImageVector? = null
