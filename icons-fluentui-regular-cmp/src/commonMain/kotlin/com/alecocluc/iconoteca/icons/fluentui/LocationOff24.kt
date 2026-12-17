package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocationOff24: ImageVector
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
                moveToRelative(3.65f, 4.71f)
                arcToRelative(7.2f, 7.2f, 0f, false, false, 1.03f, 8.9f)
                lineToRelative(1.49f, 1.46f)
                lineToRelative(3.09f, 3f)
                curveToRelative(0.29f, 0.28f, 0.75f, 0.28f, 1.04f, 0f)
                lineToRelative(3.4f, -3.3f)
                lineToRelative(-2.7f, -2.71f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -4.5f, -4.5f)
                lineTo(5.87f, 6.93f)
                close()
                moveToRelative(1f, -3.24f)
                arcToRelative(8.71f, 8.71f, 0f, false, true, 12.17f, 12.16f)
                lineToRelative(-1.08f, -1.07f)
                arcTo(7.2f, 7.2f, 0f, false, false, 7.95f, 4.77f)
                lineTo(6.87f, 3.69f)
                close()
                moveTo(12f, 7.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.31f, 4.63f)
                lineToRelative(-1.32f, -1.32f)
                arcToRelative(2f, 2f, 0f, false, false, -1.8f, -1.8f)
                lineToRelative(-1.32f, -1.32f)
                arcTo(3.5f, 3.5f, 0f, false, true, 12f, 7.5f)
                close()
            }
        }.build()
        return _LocationOff24!!
    }

@Suppress("ObjectPropertyName")
private var _LocationOff24: ImageVector? = null
