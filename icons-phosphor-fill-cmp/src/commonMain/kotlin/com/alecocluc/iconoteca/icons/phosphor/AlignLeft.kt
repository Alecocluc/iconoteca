package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.AlignLeft: ImageVector
    get() {
        if (_AlignLeft != null) {
            return _AlignLeft!!
        }
        _AlignLeft = ImageVector.Builder(
            name = "AlignLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 152f)
                verticalLineToRelative(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(80f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(152f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, -16f)
                horizontalLineTo(216f)
                arcTo(16f, 16f, 0f, false, true, 232f, 152f)
                close()
                moveTo(40f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(40f)
                arcTo(8f, 8f, 0f, false, false, 40f, 32f)
                close()
                moveToRelative(40f, 88f)
                horizontalLineToRelative(96f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(64f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(80f)
                arcTo(16f, 16f, 0f, false, false, 64f, 64f)
                verticalLineToRelative(40f)
                arcTo(16f, 16f, 0f, false, false, 80f, 120f)
                close()
            }
        }.build()
        return _AlignLeft!!
    }

@Suppress("ObjectPropertyName")
private var _AlignLeft: ImageVector? = null
