package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Screencast: ImageVector
    get() {
        if (_Screencast != null) {
            return _Screencast!!
        }
        _Screencast = ImageVector.Builder(
            name = "Screencast",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 56f)
                verticalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(144f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(72f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, true, 40f, 42f)
                horizontalLineTo(216f)
                arcTo(14f, 14f, 0f, false, true, 230f, 56f)
                close()
                moveTo(32f, 186f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                arcTo(22f, 22f, 0f, false, false, 32f, 186f)
                close()
                moveToRelative(0f, -32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                arcToRelative(42f, 42f, 0f, false, true, 42f, 42f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                arcTo(54.06f, 54.06f, 0f, false, false, 32f, 154f)
                close()
                moveToRelative(0f, -32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                arcToRelative(74.09f, 74.09f, 0f, false, true, 74f, 74f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                arcTo(86.1f, 86.1f, 0f, false, false, 32f, 122f)
                close()
            }
        }.build()
        return _Screencast!!
    }

@Suppress("ObjectPropertyName")
private var _Screencast: ImageVector? = null
