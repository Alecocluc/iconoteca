package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.AlignRight: ImageVector
    get() {
        if (_AlignRight != null) {
            return _AlignRight!!
        }
        _AlignRight = ImageVector.Builder(
            name = "AlignRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 40f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveTo(192f, 64f)
                verticalLineToRelative(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(80f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, true, 80f, 48f)
                horizontalLineToRelative(96f)
                arcTo(16f, 16f, 0f, false, true, 192f, 64f)
                close()
                moveToRelative(-16f, 0f)
                horizontalLineTo(80f)
                verticalLineToRelative(40f)
                horizontalLineToRelative(96f)
                close()
                moveToRelative(16f, 88f)
                verticalLineToRelative(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(152f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, -16f)
                horizontalLineTo(176f)
                arcTo(16f, 16f, 0f, false, true, 192f, 152f)
                close()
                moveToRelative(-16f, 0f)
                horizontalLineTo(40f)
                verticalLineToRelative(40f)
                horizontalLineTo(176f)
                close()
            }
        }.build()
        return _AlignRight!!
    }

@Suppress("ObjectPropertyName")
private var _AlignRight: ImageVector? = null
