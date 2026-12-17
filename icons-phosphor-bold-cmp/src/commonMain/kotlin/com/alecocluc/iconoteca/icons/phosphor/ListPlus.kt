package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ListPlus: ImageVector
    get() {
        if (_ListPlus != null) {
            return _ListPlus!!
        }
        _ListPlus = ImageVector.Builder(
            name = "ListPlus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(28f, 64f)
                arcTo(12f, 12f, 0f, false, true, 40f, 52f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, true, 28f, 64f)
                close()
                moveToRelative(12f, 76f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveToRelative(104f, 40f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(144f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(88f, 0f)
                horizontalLineTo(220f)
                verticalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(12f)
                horizontalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(204f)
                horizontalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
            }
        }.build()
        return _ListPlus!!
    }

@Suppress("ObjectPropertyName")
private var _ListPlus: ImageVector? = null
