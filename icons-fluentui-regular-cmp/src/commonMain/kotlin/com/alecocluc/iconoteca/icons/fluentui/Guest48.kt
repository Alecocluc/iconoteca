package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Guest48: ImageVector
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
                moveTo(24f, 15f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, -11f)
                close()
                moveToRelative(-3f, 5.5f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveToRelative(-7f, 11.3f)
                curveToRelative(0f, -2.1f, 1.7f, -3.8f, 3.8f, -3.8f)
                horizontalLineToRelative(12.4f)
                curveToRelative(2.1f, 0f, 3.8f, 1.7f, 3.8f, 3.8f)
                curveToRelative(0f, 2.4f, -1.2f, 4.27f, -3.07f, 5.48f)
                curveTo(29.1f, 38.45f, 26.65f, 39f, 24f, 39f)
                curveToRelative(-2.65f, 0f, -5.1f, -0.55f, -6.93f, -1.72f)
                arcTo(6.33f, 6.33f, 0f, false, true, 14f, 31.8f)
                close()
                moveToRelative(3.8f, -1.3f)
                curveToRelative(-0.72f, 0f, -1.3f, 0.58f, -1.3f, 1.3f)
                curveToRelative(0f, 1.46f, 0.68f, 2.57f, 1.93f, 3.37f)
                curveToRelative(1.3f, 0.84f, 3.22f, 1.33f, 5.57f, 1.33f)
                reflectiveCurveToRelative(4.28f, -0.5f, 5.57f, -1.33f)
                arcToRelative(3.83f, 3.83f, 0f, false, false, 1.93f, -3.37f)
                curveToRelative(0f, -0.72f, -0.58f, -1.3f, -1.3f, -1.3f)
                horizontalLineTo(17.8f)
                close()
                moveTo(21.25f, 9f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(5.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-5.5f)
                close()
                moveToRelative(14.5f, -5f)
                curveTo(38.1f, 4f, 40f, 5.9f, 40f, 8.25f)
                verticalLineToRelative(31.5f)
                curveTo(40f, 42.1f, 38.1f, 44f, 35.75f, 44f)
                horizontalLineToRelative(-23.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 8f, 39.75f)
                verticalLineTo(8.25f)
                curveTo(8f, 5.9f, 9.9f, 4f, 12.25f, 4f)
                horizontalLineToRelative(23.5f)
                close()
                moveTo(10.5f, 8.25f)
                verticalLineToRelative(31.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(23.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(8.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-23.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                close()
            }
        }.build()
        return _Guest48!!
    }

@Suppress("ObjectPropertyName")
private var _Guest48: ImageVector? = null
