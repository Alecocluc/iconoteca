package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CallSquare24: ImageVector
    get() {
        if (_CallSquare24 != null) {
            return _CallSquare24!!
        }
        _CallSquare24 = ImageVector.Builder(
            name = "CallSquare24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(6.25f)
                close()
                moveTo(4.5f, 6.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(6.25f)
                close()
                moveToRelative(3.4f, 3.53f)
                curveTo(8.98f, 9.28f, 10.43f, 9f, 12f, 9f)
                curveToRelative(1.57f, 0f, 3.02f, 0.29f, 4.1f, 0.78f)
                curveToRelative(1.02f, 0.46f, 1.9f, 1.21f, 1.9f, 2.22f)
                verticalLineToRelative(1.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.62f, 1.5f)
                lineToRelative(-1.18f, -0.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.34f, -1.18f)
                lineToRelative(-0.29f, -1.33f)
                arcToRelative(0.3f, 0.3f, 0f, false, false, -0.03f, -0.1f)
                arcToRelative(0.08f, 0.08f, 0f, false, false, -0.02f, 0f)
                curveToRelative(-0.2f, -0.11f, -0.66f, -0.29f, -1.52f, -0.29f)
                reflectiveCurveToRelative(-1.32f, 0.18f, -1.52f, 0.28f)
                lineToRelative(-0.02f, 0.02f)
                arcToRelative(0.3f, 0.3f, 0f, false, false, -0.03f, 0.1f)
                lineToRelative(-0.29f, 1.32f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8.8f, 14.9f)
                lineToRelative(-1.18f, 0.1f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6f, 13.5f)
                verticalLineTo(12f)
                curveToRelative(0f, -1f, 0.88f, -1.76f, 1.9f, -2.22f)
                close()
            }
        }.build()
        return _CallSquare24!!
    }

@Suppress("ObjectPropertyName")
private var _CallSquare24: ImageVector? = null
