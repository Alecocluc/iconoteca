package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CompassNorthwest20: ImageVector
    get() {
        if (_CompassNorthwest20 != null) {
            return _CompassNorthwest20!!
        }
        _CompassNorthwest20 = ImageVector.Builder(
            name = "CompassNorthwest20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 10f)
                arcToRelative(7f, 7f, 0f, true, true, 14f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, -14f, 0f)
                close()
                moveToRelative(7f, -8f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(6.1f, 7.42f)
                arcTo(1f, 1f, 0f, false, true, 7.42f, 6.1f)
                lineToRelative(3.26f, 1.48f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 1.74f, 1.74f)
                lineToRelative(1.48f, 3.26f)
                arcToRelative(1f, 1f, 0f, false, true, -1.32f, 1.32f)
                lineToRelative(-3.26f, -1.48f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -1.74f, -1.74f)
                lineTo(6.1f, 7.42f)
                close()
                moveToRelative(4.17f, 1.07f)
                lineTo(7f, 7.01f)
                lineToRelative(1.48f, 3.26f)
                curveToRelative(0.25f, 0.55f, 0.7f, 0.99f, 1.24f, 1.24f)
                lineTo(13f, 12.99f)
                lineToRelative(-1.48f, -3.26f)
                curveToRelative(-0.25f, -0.55f, -0.7f, -0.99f, -1.24f, -1.24f)
                close()
            }
        }.build()
        return _CompassNorthwest20!!
    }

@Suppress("ObjectPropertyName")
private var _CompassNorthwest20: ImageVector? = null
