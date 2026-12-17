package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CompassNorthwest16: ImageVector
    get() {
        if (_CompassNorthwest16 != null) {
            return _CompassNorthwest16!!
        }
        _CompassNorthwest16 = ImageVector.Builder(
            name = "CompassNorthwest16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, true, true, 0f, 14f)
                arcTo(7f, 7f, 0f, false, true, 8f, 1f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                arcTo(6f, 6f, 0f, false, false, 8f, 2f)
                close()
                moveTo(4.6f, 5.9f)
                arcToRelative(1f, 1f, 0f, false, true, 1.3f, -1.3f)
                lineToRelative(2.55f, 1.04f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 1.9f, 1.91f)
                lineToRelative(1.05f, 2.54f)
                arcToRelative(1f, 1f, 0f, false, true, -1.3f, 1.3f)
                lineToRelative(-2.55f, -1.04f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -1.9f, -1.9f)
                lineTo(4.6f, 5.9f)
                close()
                moveToRelative(1.97f, 2.17f)
                curveToRelative(0.26f, 0.61f, 0.75f, 1.1f, 1.36f, 1.36f)
                lineToRelative(2.55f, 1.04f)
                lineToRelative(-1.05f, -2.54f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.36f, -1.36f)
                lineTo(5.53f, 5.52f)
                lineToRelative(1.04f, 2.55f)
                close()
            }
        }.build()
        return _CompassNorthwest16!!
    }

@Suppress("ObjectPropertyName")
private var _CompassNorthwest16: ImageVector? = null
