package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.AlignLeftSimple: ImageVector
    get() {
        if (_AlignLeftSimple != null) {
            return _AlignLeftSimple!!
        }
        _AlignLeftSimple = ImageVector.Builder(
            name = "AlignLeftSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(44f, 56f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveTo(244f, 96f)
                verticalLineToRelative(64f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(80f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(96f)
                arcTo(20f, 20f, 0f, false, true, 80f, 76f)
                horizontalLineTo(224f)
                arcTo(20f, 20f, 0f, false, true, 244f, 96f)
                close()
                moveToRelative(-24f, 4f)
                horizontalLineTo(84f)
                verticalLineToRelative(56f)
                horizontalLineTo(220f)
                close()
            }
        }.build()
        return _AlignLeftSimple!!
    }

@Suppress("ObjectPropertyName")
private var _AlignLeftSimple: ImageVector? = null
