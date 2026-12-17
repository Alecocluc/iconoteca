package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlignRight48: ImageVector
    get() {
        if (_AlignRight48 != null) {
            return _AlignRight48!!
        }
        _AlignRight48 = ImageVector.Builder(
            name = "AlignRight48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(41.5f, 5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(37.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineTo(5.25f)
                close()
                moveTo(32.25f, 26f)
                curveToRelative(2.35f, 0f, 4.25f, 1.9f, 4.25f, 4.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 2.35f, -1.9f, 4.25f, -4.25f, 4.25f)
                horizontalLineToRelative(-15f)
                arcTo(4.25f, 4.25f, 0f, false, true, 13f, 35.75f)
                verticalLineToRelative(-5.5f)
                curveTo(13f, 27.9f, 14.9f, 26f, 17.25f, 26f)
                horizontalLineToRelative(15f)
                close()
                moveTo(34f, 30.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-15f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(15f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-5.5f)
                close()
                moveToRelative(2.5f, -18f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 2.35f, -1.9f, 4.25f, -4.25f, 4.25f)
                horizontalLineTo(10f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -4.25f, -4.25f)
                verticalLineToRelative(-5.5f)
                curveTo(5.75f, 9.9f, 7.65f, 8f, 10f, 8f)
                horizontalLineToRelative(22.25f)
                curveToRelative(2.35f, 0f, 4.25f, 1.9f, 4.25f, 4.25f)
                close()
                moveToRelative(-2.5f, 5.5f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(10f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(22.25f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                close()
            }
        }.build()
        return _AlignRight48!!
    }

@Suppress("ObjectPropertyName")
private var _AlignRight48: ImageVector? = null
