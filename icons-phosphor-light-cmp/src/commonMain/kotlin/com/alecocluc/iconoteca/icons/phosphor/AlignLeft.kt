package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.AlignLeft: ImageVector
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
                moveTo(46f, 40f)
                verticalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(20f, 64f)
                verticalLineTo(64f)
                arcTo(14f, 14f, 0f, false, true, 80f, 50f)
                horizontalLineToRelative(96f)
                arcToRelative(14f, 14f, 0f, false, true, 14f, 14f)
                verticalLineToRelative(40f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(80f)
                arcTo(14f, 14f, 0f, false, true, 66f, 104f)
                close()
                moveToRelative(12f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(96f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(64f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(80f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                close()
                moveToRelative(152f, 48f)
                verticalLineToRelative(40f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(80f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(152f)
                arcToRelative(14f, 14f, 0f, false, true, 14f, -14f)
                horizontalLineTo(216f)
                arcTo(14f, 14f, 0f, false, true, 230f, 152f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(80f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(40f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                close()
            }
        }.build()
        return _AlignLeft!!
    }

@Suppress("ObjectPropertyName")
private var _AlignLeft: ImageVector? = null
