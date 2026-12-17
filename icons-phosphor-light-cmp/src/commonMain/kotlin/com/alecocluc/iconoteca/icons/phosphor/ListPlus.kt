package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ListPlus: ImageVector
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
                moveTo(34f, 64f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(40f)
                arcTo(6f, 6f, 0f, false, true, 34f, 64f)
                close()
                moveToRelative(6f, 70f)
                horizontalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
                moveToRelative(104f, 52f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(144f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(88f, 0f)
                horizontalLineTo(214f)
                verticalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(18f)
                horizontalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(198f)
                horizontalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
            }
        }.build()
        return _ListPlus!!
    }

@Suppress("ObjectPropertyName")
private var _ListPlus: ImageVector? = null
