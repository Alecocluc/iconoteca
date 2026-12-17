package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Bridge: ImageVector
    get() {
        if (_Bridge != null) {
            return _Bridge!!
        }
        _Bridge = ImageVector.Builder(
            name = "Bridge",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 156f)
                horizontalLineTo(204f)
                verticalLineTo(111.49f)
                arcToRelative(76.39f, 76.39f, 0f, false, false, 23.49f, 15f)
                arcToRelative(12f, 12f, 0f, false, false, 9f, -22.25f)
                arcTo(51.81f, 51.81f, 0f, false, true, 204f, 56f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                arcTo(52f, 52f, 0f, false, true, 76f, 56f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                arcToRelative(51.81f, 51.81f, 0f, false, true, -32.5f, 48.22f)
                arcToRelative(12f, 12f, 0f, true, false, 9f, 22.25f)
                arcToRelative(76.39f, 76.39f, 0f, false, false, 23.49f, -15f)
                verticalLineTo(156f)
                horizontalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(52f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(180f)
                horizontalLineTo(180f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(180f)
                horizontalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(-92f, -24.95f)
                verticalLineTo(156f)
                horizontalLineTo(116f)
                verticalLineTo(131.05f)
                arcToRelative(76.26f, 76.26f, 0f, false, false, 24f, 0f)
                close()
                moveTo(76f, 111.38f)
                arcToRelative(76.44f, 76.44f, 0f, false, false, 16f, 11.53f)
                verticalLineTo(156f)
                horizontalLineTo(76f)
                close()
                moveTo(164f, 156f)
                verticalLineTo(122.91f)
                arcToRelative(76.44f, 76.44f, 0f, false, false, 16f, -11.53f)
                verticalLineTo(156f)
                close()
            }
        }.build()
        return _Bridge!!
    }

@Suppress("ObjectPropertyName")
private var _Bridge: ImageVector? = null
