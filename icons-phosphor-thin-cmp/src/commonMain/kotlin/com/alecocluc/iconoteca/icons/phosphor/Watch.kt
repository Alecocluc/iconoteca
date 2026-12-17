package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Watch: ImageVector
    get() {
        if (_Watch != null) {
            return _Watch!!
        }
        _Watch = ImageVector.Builder(
            name = "Watch",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204f, 128f)
                arcToRelative(75.94f, 75.94f, 0f, false, false, -32.35f, -62.16f)
                lineToRelative(-6.52f, -36f)
                arcTo(12f, 12f, 0f, false, false, 153.32f, 20f)
                horizontalLineTo(102.68f)
                arcToRelative(12f, 12f, 0f, false, false, -11.81f, 9.86f)
                lineToRelative(-6.52f, 36f)
                arcToRelative(75.89f, 75.89f, 0f, false, false, 0f, 124.32f)
                lineToRelative(6.52f, 36f)
                arcTo(12f, 12f, 0f, false, false, 102.68f, 236f)
                horizontalLineToRelative(50.64f)
                arcToRelative(12f, 12f, 0f, false, false, 11.81f, -9.86f)
                lineToRelative(6.52f, -36f)
                arcTo(75.94f, 75.94f, 0f, false, false, 204f, 128f)
                close()
                moveTo(98.74f, 31.29f)
                arcTo(4f, 4f, 0f, false, true, 102.68f, 28f)
                horizontalLineToRelative(50.64f)
                arcToRelative(4f, 4f, 0f, false, true, 3.94f, 3.29f)
                lineToRelative(5.26f, 29f)
                arcToRelative(75.69f, 75.69f, 0f, false, false, -69f, 0f)
                close()
                moveToRelative(58.52f, 193.42f)
                arcToRelative(4f, 4f, 0f, false, true, -3.94f, 3.29f)
                horizontalLineTo(102.68f)
                arcToRelative(4f, 4f, 0f, false, true, -3.94f, -3.29f)
                lineToRelative(-5.26f, -29f)
                arcToRelative(75.69f, 75.69f, 0f, false, false, 69f, 0f)
                close()
                moveTo(128f, 196f)
                arcToRelative(68f, 68f, 0f, true, true, 68f, -68f)
                arcTo(68.07f, 68.07f, 0f, false, true, 128f, 196f)
                close()
                moveToRelative(44f, -68f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(128f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(36f)
                horizontalLineToRelative(36f)
                arcTo(4f, 4f, 0f, false, true, 172f, 128f)
                close()
            }
        }.build()
        return _Watch!!
    }

@Suppress("ObjectPropertyName")
private var _Watch: ImageVector? = null
