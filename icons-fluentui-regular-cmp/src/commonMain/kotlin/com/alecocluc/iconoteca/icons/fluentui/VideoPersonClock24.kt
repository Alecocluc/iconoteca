package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoPersonClock24: ImageVector
    get() {
        if (_VideoPersonClock24 != null) {
            return _VideoPersonClock24!!
        }
        _VideoPersonClock24 = ImageVector.Builder(
            name = "VideoPersonClock24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 5.25f)
                curveTo(22f, 4.01f, 20.99f, 3f, 19.75f, 3f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 3f, 2f, 4f, 2f, 5.25f)
                verticalLineToRelative(11.5f)
                curveTo(2f, 18f, 3f, 19f, 4.25f, 19f)
                horizontalLineToRelative(6.93f)
                arcToRelative(6.52f, 6.52f, 0f, false, true, -0.18f, -1.5f)
                horizontalLineTo(8.5f)
                verticalLineTo(14.7f)
                curveToRelative(0.03f, -0.1f, 0.13f, -0.19f, 0.25f, -0.19f)
                horizontalLineToRelative(2.98f)
                curveToRelative(0.29f, -0.55f, 0.65f, -1.06f, 1.08f, -1.5f)
                horizontalLineTo(8.61f)
                curveToRelative(-0.9f, 0.08f, -1.61f, 0.83f, -1.61f, 1.75f)
                verticalLineToRelative(2.75f)
                horizontalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(5.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(15.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(6.48f)
                curveToRelative(0.55f, 0.29f, 1.05f, 0.65f, 1.5f, 1.08f)
                verticalLineTo(5.25f)
                close()
                moveTo(15f, 9f)
                arcToRelative(3f, 3f, 0f, true, false, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, false, 6f, 0f)
                close()
                moveToRelative(-4.5f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveTo(17.5f, 14f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(17f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _VideoPersonClock24!!
    }

@Suppress("ObjectPropertyName")
private var _VideoPersonClock24: ImageVector? = null
