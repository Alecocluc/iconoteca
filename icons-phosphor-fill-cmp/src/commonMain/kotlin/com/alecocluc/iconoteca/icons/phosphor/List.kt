package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.List: ImageVector
    get() {
        if (_List != null) {
            return _List!!
        }
        _List = ImageVector.Builder(
            name = "List",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 120f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 120f)
                close()
                moveToRelative(-8f, 56f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(184f)
                arcTo(8f, 8f, 0f, false, false, 216f, 176f)
                close()
                moveToRelative(0f, -128f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(56f)
                arcTo(8f, 8f, 0f, false, false, 216f, 48f)
                close()
            }
        }.build()
        return _List!!
    }

@Suppress("ObjectPropertyName")
private var _List: ImageVector? = null
