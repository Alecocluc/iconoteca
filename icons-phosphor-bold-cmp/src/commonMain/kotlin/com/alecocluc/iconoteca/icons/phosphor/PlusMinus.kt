package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PlusMinus: ImageVector
    get() {
        if (_PlusMinus != null) {
            return _PlusMinus!!
        }
        _PlusMinus = ImageVector.Builder(
            name = "PlusMinus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208.49f, 64.49f)
                lineToRelative(-144f, 144f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineToRelative(144f, -144f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                close()
                moveTo(60f, 112f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(84f)
                horizontalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(84f)
                verticalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(60f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(60f)
                close()
                moveToRelative(164f, 60f)
                horizontalLineTo(144f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
            }
        }.build()
        return _PlusMinus!!
    }

@Suppress("ObjectPropertyName")
private var _PlusMinus: ImageVector? = null
