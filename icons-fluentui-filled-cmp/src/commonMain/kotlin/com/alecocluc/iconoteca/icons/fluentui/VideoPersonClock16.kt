package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoPersonClock16: ImageVector
    get() {
        if (_VideoPersonClock16 != null) {
            return _VideoPersonClock16!!
        }
        _VideoPersonClock16 = ImageVector.Builder(
            name = "VideoPersonClock16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 5f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveTo(1.75f, 1f)
                curveTo(0.78f, 1f, 0f, 1.78f, 0f, 2.75f)
                verticalLineToRelative(6.5f)
                curveTo(0f, 10.22f, 0.78f, 11f, 1.75f, 11f)
                horizontalLineToRelative(4.27f)
                curveToRelative(0.1f, -1.13f, 0.55f, -2.17f, 1.24f, -3f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(1f)
                horizontalLineTo(1.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 1f, 9.25f)
                verticalLineToRelative(-6.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(3.46f)
                curveToRelative(0.35f, 0.1f, 0.68f, 0.23f, 1f, 0.39f)
                verticalLineTo(2.75f)
                curveTo(14f, 1.78f, 13.22f, 1f, 12.25f, 1f)
                horizontalLineTo(1.75f)
                close()
                moveTo(16f, 11.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveTo(11.5f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-1f)
                verticalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _VideoPersonClock16!!
    }

@Suppress("ObjectPropertyName")
private var _VideoPersonClock16: ImageVector? = null
