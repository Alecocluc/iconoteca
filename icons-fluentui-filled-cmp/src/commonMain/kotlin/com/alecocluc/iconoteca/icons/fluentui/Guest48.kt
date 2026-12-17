package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Guest48: ImageVector
    get() {
        if (_Guest48 != null) {
            return _Guest48!!
        }
        _Guest48 = ImageVector.Builder(
            name = "Guest48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(35.75f, 4f)
                curveTo(38.1f, 4f, 40f, 5.9f, 40f, 8.25f)
                verticalLineToRelative(31.5f)
                curveTo(40f, 42.1f, 38.1f, 44f, 35.75f, 44f)
                horizontalLineToRelative(-23.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 8f, 39.75f)
                verticalLineTo(8.25f)
                curveTo(8f, 5.9f, 9.9f, 4f, 12.25f, 4f)
                horizontalLineToRelative(23.5f)
                close()
                moveTo(20f, 10.25f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(5.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-5.5f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                close()
                moveTo(18.5f, 20.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -11f, 0f)
                close()
                moveToRelative(-0.7f, 7.5f)
                arcToRelative(3.8f, 3.8f, 0f, false, false, -3.8f, 3.8f)
                curveToRelative(0f, 2.4f, 1.2f, 4.27f, 3.07f, 5.48f)
                curveTo(18.9f, 38.45f, 21.35f, 39f, 24f, 39f)
                curveToRelative(2.65f, 0f, 5.1f, -0.55f, 6.93f, -1.72f)
                arcTo(6.33f, 6.33f, 0f, false, false, 34f, 31.8f)
                curveToRelative(0f, -2.1f, -1.7f, -3.8f, -3.8f, -3.8f)
                horizontalLineTo(17.8f)
                close()
            }
        }.build()
        return _Guest48!!
    }

@Suppress("ObjectPropertyName")
private var _Guest48: ImageVector? = null
