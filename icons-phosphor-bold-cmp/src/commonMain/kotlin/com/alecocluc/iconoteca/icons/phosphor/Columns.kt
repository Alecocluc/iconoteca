package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Columns: ImageVector
    get() {
        if (_Columns != null) {
            return _Columns!!
        }
        _Columns = ImageVector.Builder(
            name = "Columns",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(100f, 28f)
                horizontalLineTo(64f)
                arcTo(20f, 20f, 0f, false, false, 44f, 48f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(36f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 100f, 28f)
                close()
                moveTo(96f, 204f)
                horizontalLineTo(68f)
                verticalLineTo(52f)
                horizontalLineTo(96f)
                close()
                moveTo(192f, 28f)
                horizontalLineTo(156f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(36f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 192f, 28f)
                close()
                moveToRelative(-4f, 176f)
                horizontalLineTo(160f)
                verticalLineTo(52f)
                horizontalLineToRelative(28f)
                close()
            }
        }.build()
        return _Columns!!
    }

@Suppress("ObjectPropertyName")
private var _Columns: ImageVector? = null
