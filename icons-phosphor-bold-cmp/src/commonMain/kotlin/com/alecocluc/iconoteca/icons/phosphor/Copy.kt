package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Copy: ImageVector
    get() {
        if (_Copy != null) {
            return _Copy!!
        }
        _Copy = ImageVector.Builder(
            name = "Copy",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 28f)
                horizontalLineTo(88f)
                arcTo(12f, 12f, 0f, false, false, 76f, 40f)
                verticalLineTo(76f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 88f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(180f)
                horizontalLineToRelative(36f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 216f, 28f)
                close()
                moveTo(156f, 204f)
                horizontalLineTo(52f)
                verticalLineTo(100f)
                horizontalLineTo(156f)
                close()
                moveToRelative(48f, -48f)
                horizontalLineTo(180f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(100f)
                verticalLineTo(52f)
                horizontalLineTo(204f)
                close()
            }
        }.build()
        return _Copy!!
    }

@Suppress("ObjectPropertyName")
private var _Copy: ImageVector? = null
