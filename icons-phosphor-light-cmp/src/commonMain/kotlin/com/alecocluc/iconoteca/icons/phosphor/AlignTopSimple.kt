package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.AlignTopSimple: ImageVector
    get() {
        if (_AlignTopSimple != null) {
            return _AlignTopSimple!!
        }
        _AlignTopSimple = ImageVector.Builder(
            name = "AlignTopSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(206f, 32f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(200f)
                arcTo(6f, 6f, 0f, false, true, 206f, 32f)
                close()
                moveTo(174f, 72f)
                verticalLineTo(224f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(96f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(72f)
                arcTo(14f, 14f, 0f, false, true, 96f, 58f)
                horizontalLineToRelative(64f)
                arcTo(14f, 14f, 0f, false, true, 174f, 72f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(96f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineTo(224f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(64f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                close()
            }
        }.build()
        return _AlignTopSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AlignTopSimple: ImageVector? = null
