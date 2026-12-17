package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.UserSquare: ImageVector
    get() {
        if (_UserSquare != null) {
            return _UserSquare!!
        }
        _UserSquare = ImageVector.Builder(
            name = "UserSquare",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 28f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 48f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 208f, 28f)
                close()
                moveToRelative(-4f, 24f)
                verticalLineTo(196.24f)
                arcToRelative(83.63f, 83.63f, 0f, false, false, -39.08f, -39.67f)
                arcToRelative(52f, 52f, 0f, true, false, -73.84f, 0f)
                arcTo(83.63f, 83.63f, 0f, false, false, 52f, 196.24f)
                verticalLineTo(52f)
                close()
                moveTo(100f, 120f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, 28f)
                arcTo(28f, 28f, 0f, false, true, 100f, 120f)
                close()
                moveToRelative(28f, 52f)
                arcToRelative(59.34f, 59.34f, 0f, false, true, 37.69f, 13.31f)
                arcTo(60.45f, 60.45f, 0f, false, true, 181.06f, 204f)
                horizontalLineTo(74.94f)
                arcToRelative(60.45f, 60.45f, 0f, false, true, 15.37f, -18.69f)
                arcTo(59.34f, 59.34f, 0f, false, true, 128f, 172f)
                close()
            }
        }.build()
        return _UserSquare!!
    }

@Suppress("ObjectPropertyName")
private var _UserSquare: ImageVector? = null
