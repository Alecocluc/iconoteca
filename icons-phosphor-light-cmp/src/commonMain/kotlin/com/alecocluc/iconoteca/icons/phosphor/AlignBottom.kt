package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.AlignBottom: ImageVector
    get() {
        if (_AlignBottom != null) {
            return _AlignBottom!!
        }
        _AlignBottom = ImageVector.Builder(
            name = "AlignBottom",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222f, 216f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(216f)
                arcTo(6f, 6f, 0f, false, true, 222f, 216f)
                close()
                moveToRelative(-84f, -40f)
                verticalLineTo(80f)
                arcToRelative(14f, 14f, 0f, false, true, 14f, -14f)
                horizontalLineToRelative(40f)
                arcToRelative(14f, 14f, 0f, false, true, 14f, 14f)
                verticalLineToRelative(96f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(152f)
                arcTo(14f, 14f, 0f, false, true, 138f, 176f)
                close()
                moveToRelative(12f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(40f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(80f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(152f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                close()
                moveTo(50f, 176f)
                verticalLineTo(40f)
                arcTo(14f, 14f, 0f, false, true, 64f, 26f)
                horizontalLineToRelative(40f)
                arcToRelative(14f, 14f, 0f, false, true, 14f, 14f)
                verticalLineTo(176f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(64f)
                arcTo(14f, 14f, 0f, false, true, 50f, 176f)
                close()
                moveToRelative(12f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineToRelative(40f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(64f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                close()
            }
        }.build()
        return _AlignBottom!!
    }

@Suppress("ObjectPropertyName")
private var _AlignBottom: ImageVector? = null
