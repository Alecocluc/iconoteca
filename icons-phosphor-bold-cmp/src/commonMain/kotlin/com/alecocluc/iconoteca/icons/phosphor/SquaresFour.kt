package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SquaresFour: ImageVector
    get() {
        if (_SquaresFour != null) {
            return _SquaresFour!!
        }
        _SquaresFour = ImageVector.Builder(
            name = "SquaresFour",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(100f, 36f)
                horizontalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 36f, 56f)
                verticalLineToRelative(44f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(44f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 100f, 36f)
                close()
                moveTo(96f, 96f)
                horizontalLineTo(60f)
                verticalLineTo(60f)
                horizontalLineTo(96f)
                close()
                moveTo(200f, 36f)
                horizontalLineTo(156f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(44f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(44f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 200f, 36f)
                close()
                moveToRelative(-4f, 60f)
                horizontalLineTo(160f)
                verticalLineTo(60f)
                horizontalLineToRelative(36f)
                close()
                moveToRelative(-96f, 40f)
                horizontalLineTo(56f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(44f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(44f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(156f)
                arcTo(20f, 20f, 0f, false, false, 100f, 136f)
                close()
                moveToRelative(-4f, 60f)
                horizontalLineTo(60f)
                verticalLineTo(160f)
                horizontalLineTo(96f)
                close()
                moveToRelative(104f, -60f)
                horizontalLineTo(156f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(44f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(44f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(156f)
                arcTo(20f, 20f, 0f, false, false, 200f, 136f)
                close()
                moveToRelative(-4f, 60f)
                horizontalLineTo(160f)
                verticalLineTo(160f)
                horizontalLineToRelative(36f)
                close()
            }
        }.build()
        return _SquaresFour!!
    }

@Suppress("ObjectPropertyName")
private var _SquaresFour: ImageVector? = null
