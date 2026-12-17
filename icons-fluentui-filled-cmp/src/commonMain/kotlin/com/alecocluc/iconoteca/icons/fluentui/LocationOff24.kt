package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocationOff24: ImageVector
    get() {
        if (_LocationOff24 != null) {
            return _LocationOff24!!
        }
        _LocationOff24 = ImageVector.Builder(
            name = "LocationOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.22f, 2.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(18.5f, 18.5f)
                lineToRelative(0.05f, 0.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.05f, 1.05f)
                lineToRelative(-0.06f, -0.05f)
                lineToRelative(-3.74f, -3.74f)
                lineToRelative(-0.01f, 0.02f)
                lineToRelative(-3.4f, 3.3f)
                curveToRelative(-0.88f, 0.85f, -2.26f, 0.85f, -3.13f, 0f)
                lineToRelative(-3.5f, -3.39f)
                lineToRelative(-1.1f, -1.09f)
                arcTo(8.7f, 8.7f, 0f, false, true, 4.8f, 5.85f)
                lineTo(2.22f, 3.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveToRelative(4.65f, 1.47f)
                arcToRelative(8.71f, 8.71f, 0f, false, true, 12.17f, 12.16f)
                lineToRelative(-4.13f, -4.12f)
                arcToRelative(3f, 3f, 0f, false, false, -3.63f, -3.63f)
                lineTo(6.86f, 3.68f)
                close()
                moveToRelative(2.25f, 6.49f)
                arcToRelative(3f, 3f, 0f, false, false, 3.7f, 3.7f)
                lineToRelative(-3.7f, -3.7f)
                close()
            }
        }.build()
        return _LocationOff24!!
    }

@Suppress("ObjectPropertyName")
private var _LocationOff24: ImageVector? = null
