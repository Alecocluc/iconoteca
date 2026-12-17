package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Pause24: ImageVector
    get() {
        if (_Pause24 != null) {
            return _Pause24!!
        }
        _Pause24 = ImageVector.Builder(
            name = "Pause24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 3f)
                curveTo(5.01f, 3f, 4f, 4f, 4f, 5.25f)
                verticalLineToRelative(13.5f)
                curveTo(4f, 19.99f, 5f, 21f, 6.25f, 21f)
                horizontalLineToRelative(2.5f)
                curveTo(9.99f, 21f, 11f, 20f, 11f, 18.75f)
                verticalLineTo(5.25f)
                curveTo(11f, 4.01f, 10f, 3f, 8.75f, 3f)
                horizontalLineToRelative(-2.5f)
                close()
                moveTo(5.5f, 5.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(5.25f)
                close()
                moveTo(15.25f, 3f)
                curveTo(14.01f, 3f, 13f, 4f, 13f, 5.25f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(2.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(5.25f)
                curveTo(20f, 4.01f, 19f, 3f, 17.75f, 3f)
                horizontalLineToRelative(-2.5f)
                close()
                moveToRelative(-0.75f, 2.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(5.25f)
                close()
            }
        }.build()
        return _Pause24!!
    }

@Suppress("ObjectPropertyName")
private var _Pause24: ImageVector? = null
