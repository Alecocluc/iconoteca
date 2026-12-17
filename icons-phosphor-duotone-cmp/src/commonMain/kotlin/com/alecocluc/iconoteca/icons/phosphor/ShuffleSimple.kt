package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ShuffleSimple: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(48f, 48f)
                lineToRelative(80f, 80f)
                lineTo(48f, 208f)
                close()
                moveToRelative(80f, 80f)
                lineToRelative(80f, 80f)
                verticalLineTo(48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 48f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(67.31f)
                lineTo(156.28f, 111f)
                arcTo(8f, 8f, 0f, false, true, 145f, 99.72f)
                lineTo(188.69f, 56f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(40f)
                arcTo(8f, 8f, 0f, false, true, 216f, 48f)
                close()
                moveToRelative(-8f, 112f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(20.69f)
                lineTo(53.66f, 42.34f)
                arcTo(8f, 8f, 0f, false, false, 42.34f, 53.66f)
                lineTo(188.69f, 200f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(168f)
                arcTo(8f, 8f, 0f, false, false, 208f, 160f)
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
