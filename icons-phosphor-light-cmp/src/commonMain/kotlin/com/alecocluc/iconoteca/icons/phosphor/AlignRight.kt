package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.AlignRight: ImageVector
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
                moveTo(222f, 40f)
                verticalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveTo(190f, 64f)
                verticalLineToRelative(40f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(80f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(64f)
                arcTo(14f, 14f, 0f, false, true, 80f, 50f)
                horizontalLineToRelative(96f)
                arcTo(14f, 14f, 0f, false, true, 190f, 64f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(80f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(40f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(96f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                close()
                moveToRelative(12f, 88f)
                verticalLineToRelative(40f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(40f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(152f)
                arcToRelative(14f, 14f, 0f, false, true, 14f, -14f)
                horizontalLineTo(176f)
                arcTo(14f, 14f, 0f, false, true, 190f, 152f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(40f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineTo(176f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                close()
            }
        }.build()
        return _AlignRight!!
    }

@Suppress("ObjectPropertyName")
private var _AlignRight: ImageVector? = null
