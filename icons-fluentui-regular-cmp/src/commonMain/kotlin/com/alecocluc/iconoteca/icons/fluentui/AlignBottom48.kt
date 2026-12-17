package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AlignBottom48: ImageVector
    get() {
        if (_AlignBottom48 != null) {
            return _AlignBottom48!!
        }
        _AlignBottom48 = ImageVector.Builder(
            name = "AlignBottom48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 41.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(37.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(5.25f)
                close()
                moveTo(26f, 32.25f)
                curveToRelative(0f, 2.35f, 1.9f, 4.25f, 4.25f, 4.25f)
                horizontalLineToRelative(5.5f)
                curveToRelative(2.35f, 0f, 4.25f, -1.9f, 4.25f, -4.25f)
                verticalLineToRelative(-15f)
                curveTo(40f, 14.9f, 38.1f, 13f, 35.75f, 13f)
                horizontalLineToRelative(-5.5f)
                arcTo(4.25f, 4.25f, 0f, false, false, 26f, 17.25f)
                verticalLineToRelative(15f)
                close()
                moveTo(30.25f, 34f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-15f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(15f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-5.5f)
                close()
                moveToRelative(-18f, 2.5f)
                horizontalLineToRelative(5.5f)
                curveToRelative(2.35f, 0f, 4.25f, -1.9f, 4.25f, -4.25f)
                verticalLineTo(10f)
                curveToRelative(0f, -2.35f, -1.9f, -4.25f, -4.25f, -4.25f)
                horizontalLineToRelative(-5.5f)
                arcTo(4.25f, 4.25f, 0f, false, false, 8f, 10f)
                verticalLineToRelative(22.25f)
                curveToRelative(0f, 2.35f, 1.9f, 4.25f, 4.25f, 4.25f)
                close()
                moveToRelative(5.5f, -2.5f)
                horizontalLineToRelative(-5.5f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(10f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(22.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                close()
            }
        }.build()
        return _AlignBottom48!!
    }

@Suppress("ObjectPropertyName")
private var _AlignBottom48: ImageVector? = null
