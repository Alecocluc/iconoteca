package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FilePlus: ImageVector
    get() {
        if (_FilePlus != null) {
            return _FilePlus!!
        }
        _FilePlus = ImageVector.Builder(
            name = "FilePlus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(210.83f, 85.17f)
                lineToRelative(-56f, -56f)
                arcTo(4f, 4f, 0f, false, false, 152f, 28f)
                horizontalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 44f, 40f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(88f)
                arcTo(4f, 4f, 0f, false, false, 210.83f, 85.17f)
                close()
                moveTo(156f, 41.65f)
                lineTo(198.34f, 84f)
                horizontalLineTo(156f)
                close()
                moveTo(200f, 220f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(92f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(52f)
                verticalLineTo(216f)
                arcTo(4f, 4f, 0f, false, true, 200f, 220f)
                close()
                moveToRelative(-44f, -68f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(132f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(156f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(20f)
                verticalLineTo(128f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(20f)
                arcTo(4f, 4f, 0f, false, true, 156f, 152f)
                close()
            }
        }.build()
        return _FilePlus!!
    }

@Suppress("ObjectPropertyName")
private var _FilePlus: ImageVector? = null
