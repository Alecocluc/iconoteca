package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentFolder48: ImageVector
    get() {
        if (_DocumentFolder48 != null) {
            return _DocumentFolder48!!
        }
        _DocumentFolder48 = ImageVector.Builder(
            name = "DocumentFolder48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 8.25f)
                curveTo(8f, 5.9f, 9.9f, 4f, 12.25f, 4f)
                horizontalLineToRelative(19f)
                curveToRelative(2.35f, 0f, 4.25f, 1.9f, 4.25f, 4.25f)
                verticalLineTo(27f)
                horizontalLineToRelative(-4.15f)
                lineTo(21.18f, 16.83f)
                arcTo(6.25f, 6.25f, 0f, false, false, 16.76f, 15f)
                horizontalLineToRelative(-6.51f)
                curveToRelative(-0.8f, 0f, -1.55f, 0.15f, -2.25f, 0.42f)
                verticalLineTo(8.25f)
                close()
                moveTo(37.5f, 27f)
                horizontalLineToRelative(0.25f)
                curveToRelative(0.8f, 0f, 1.55f, 0.15f, 2.25f, 0.42f)
                verticalLineTo(13.25f)
                curveToRelative(0f, -1.72f, -1.03f, -3.2f, -2.5f, -3.87f)
                verticalLineTo(27f)
                close()
                moveTo(6f, 21.25f)
                curveTo(6f, 18.9f, 7.9f, 17f, 10.25f, 17f)
                horizontalLineToRelative(6.5f)
                curveToRelative(1.13f, 0f, 2.22f, 0.45f, 3.01f, 1.24f)
                lineTo(30.01f, 28.5f)
                curveToRelative(0.32f, 0.33f, 0.77f, 0.51f, 1.23f, 0.51f)
                horizontalLineToRelative(6.51f)
                curveTo(40.1f, 29f, 42f, 30.9f, 42f, 33.25f)
                verticalLineToRelative(4.5f)
                curveTo(42f, 41.2f, 39.2f, 44f, 35.75f, 44f)
                horizontalLineToRelative(-23.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 37.75f)
                verticalLineToRelative(-16.5f)
                close()
            }
        }.build()
        return _DocumentFolder48!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentFolder48: ImageVector? = null
