package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageAdd48: ImageVector
    get() {
        if (_ImageAdd48 != null) {
            return _ImageAdd48!!
        }
        _ImageAdd48 = ImageVector.Builder(
            name = "ImageAdd48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 13f)
                arcToRelative(11f, 11f, 0f, true, true, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, 22f, 0f)
                close()
                moveTo(14f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(6f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-6f)
                verticalLineTo(6f)
                close()
                moveToRelative(21.75f, 2.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                verticalLineToRelative(23.5f)
                curveToRelative(0f, 0.66f, -0.17f, 1.29f, -0.47f, 1.83f)
                lineTo(26.48f, 25.03f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -4.95f, 0f)
                lineTo(8.97f, 37.58f)
                arcToRelative(3.73f, 3.73f, 0f, false, true, -0.47f, -1.83f)
                verticalLineTo(25.2f)
                curveToRelative(-0.88f, -0.33f, -1.72f, -0.74f, -2.5f, -1.24f)
                verticalLineToRelative(11.79f)
                curveTo(6f, 39.2f, 8.8f, 42f, 12.25f, 42f)
                horizontalLineToRelative(23.5f)
                curveTo(39.2f, 42f, 42f, 39.2f, 42f, 35.75f)
                verticalLineToRelative(-23.5f)
                curveTo(42f, 8.8f, 39.2f, 6f, 35.75f, 6f)
                horizontalLineToRelative(-11.8f)
                curveToRelative(0.5f, 0.78f, 0.92f, 1.62f, 1.25f, 2.5f)
                horizontalLineToRelative(10.55f)
                close()
                moveToRelative(1.4f, 30.73f)
                curveToRelative(-0.44f, 0.17f, -0.9f, 0.27f, -1.4f, 0.27f)
                horizontalLineToRelative(-23.5f)
                curveToRelative(-0.5f, 0f, -0.96f, -0.1f, -1.4f, -0.27f)
                lineTo(23.3f, 26.8f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                lineToRelative(12.44f, 12.44f)
                close()
                moveTo(26f, 17.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                close()
                moveToRelative(4.5f, -2f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
            }
        }.build()
        return _ImageAdd48!!
    }

@Suppress("ObjectPropertyName")
private var _ImageAdd48: ImageVector? = null
