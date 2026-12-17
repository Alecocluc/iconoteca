package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentCopy48: ImageVector
    get() {
        if (_DocumentCopy48 != null) {
            return _DocumentCopy48!!
        }
        _DocumentCopy48 = ImageVector.Builder(
            name = "DocumentCopy48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 10.38f)
                verticalLineToRelative(23.37f)
                arcToRelative(6.75f, 6.75f, 0f, false, false, 6.75f, 6.75f)
                horizontalLineToRelative(15.37f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -3.87f, 2.5f)
                horizontalLineToRelative(-11.5f)
                arcTo(9.25f, 9.25f, 0f, false, true, 9f, 33.75f)
                verticalLineToRelative(-19.5f)
                curveToRelative(0f, -1.72f, 1.03f, -3.2f, 2.5f, -3.87f)
                close()
                moveTo(25.76f, 5f)
                curveToRelative(1.12f, 0f, 2.2f, 0.45f, 3f, 1.24f)
                lineToRelative(9f, 9f)
                curveToRelative(0.8f, 0.8f, 1.24f, 1.88f, 1.24f, 3f)
                verticalLineToRelative(15.51f)
                curveTo(39f, 36.1f, 37.1f, 38f, 34.75f, 38f)
                horizontalLineToRelative(-16.5f)
                arcTo(4.25f, 4.25f, 0f, false, true, 14f, 33.75f)
                verticalLineTo(9.25f)
                curveTo(14f, 6.9f, 15.9f, 5f, 18.25f, 5f)
                horizontalLineToRelative(7.5f)
                close()
                moveTo(25f, 7.5f)
                horizontalLineToRelative(-6.75f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(24.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(16.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(19f)
                horizontalLineToRelative(-7.25f)
                arcTo(4.25f, 4.25f, 0f, false, true, 25f, 14.96f)
                verticalLineTo(7.5f)
                close()
                moveToRelative(10.48f, 9f)
                lineTo(27.5f, 8.52f)
                verticalLineToRelative(6.23f)
                curveToRelative(0f, 0.92f, 0.7f, 1.67f, 1.6f, 1.74f)
                lineToRelative(0.15f, 0.01f)
                horizontalLineToRelative(6.23f)
                close()
            }
        }.build()
        return _DocumentCopy48!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentCopy48: ImageVector? = null
