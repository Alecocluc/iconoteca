package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TagAdd48: ImageVector
    get() {
        if (_TagAdd48 != null) {
            return _TagAdd48!!
        }
        _TagAdd48 = ImageVector.Builder(
            name = "TagAdd48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.49f, 7.24f)
                curveToRelative(0.8f, -0.8f, 1.88f, -1.24f, 3f, -1.24f)
                horizontalLineToRelative(11.26f)
                curveTo(40.1f, 6f, 42f, 7.9f, 42f, 10.25f)
                verticalLineToRelative(11.26f)
                curveToRelative(0f, 0.67f, -0.16f, 1.32f, -0.45f, 1.9f)
                arcToRelative(13f, 13f, 0f, false, false, -18.13f, 18.13f)
                curveToRelative(-1.6f, 0.8f, -3.59f, 0.54f, -4.91f, -0.79f)
                lineTo(7.25f, 29.5f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 0f, -6.02f)
                lineTo(23.49f, 7.24f)
                close()
                moveTo(33.5f, 17f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
                moveTo(45f, 34f)
                arcToRelative(11f, 11f, 0f, true, true, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, 22f, 0f)
                close()
                moveToRelative(-10f, -7f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(-6f)
                close()
            }
        }.build()
        return _TagAdd48!!
    }

@Suppress("ObjectPropertyName")
private var _TagAdd48: ImageVector? = null
