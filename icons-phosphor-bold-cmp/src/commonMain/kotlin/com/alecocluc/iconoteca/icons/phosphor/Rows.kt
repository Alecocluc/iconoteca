package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Rows: ImageVector
    get() {
        if (_Rows != null) {
            return _Rows!!
        }
        _Rows = ImageVector.Builder(
            name = "Rows",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 136f)
                horizontalLineTo(48f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(36f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(156f)
                arcTo(20f, 20f, 0f, false, false, 208f, 136f)
                close()
                moveToRelative(-4f, 52f)
                horizontalLineTo(52f)
                verticalLineTo(160f)
                horizontalLineTo(204f)
                close()
                moveToRelative(4f, -144f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 64f)
                verticalLineToRelative(36f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(64f)
                arcTo(20f, 20f, 0f, false, false, 208f, 44f)
                close()
                moveToRelative(-4f, 52f)
                horizontalLineTo(52f)
                verticalLineTo(68f)
                horizontalLineTo(204f)
                close()
            }
        }.build()
        return _Rows!!
    }

@Suppress("ObjectPropertyName")
private var _Rows: ImageVector? = null
