package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClosedCaption32: ImageVector
    get() {
        if (_ClosedCaption32 != null) {
            return _ClosedCaption32!!
        }
        _ClosedCaption32 = ImageVector.Builder(
            name = "ClosedCaption32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 13f)
                curveTo(10.24f, 13f, 9f, 14.21f, 9f, 16f)
                reflectiveCurveToRelative(1.24f, 3f, 2.5f, 3f)
                curveToRelative(0.46f, 0f, 0.9f, -0.15f, 1.27f, -0.42f)
                arcToRelative(1f, 1f, 0f, true, true, 1.17f, 1.63f)
                curveToRelative(-0.7f, 0.5f, -1.53f, 0.79f, -2.44f, 0.79f)
                curveTo(8.9f, 21f, 7f, 18.63f, 7f, 16f)
                reflectiveCurveToRelative(1.9f, -5f, 4.5f, -5f)
                curveToRelative(0.95f, 0f, 1.82f, 0.33f, 2.54f, 0.87f)
                arcToRelative(1f, 1f, 0f, true, true, -1.21f, 1.6f)
                curveToRelative(-0.4f, -0.3f, -0.85f, -0.47f, -1.33f, -0.47f)
                close()
                moveToRelative(7.5f, 3f)
                curveToRelative(0f, -1.79f, 1.24f, -3f, 2.5f, -3f)
                curveToRelative(0.48f, 0f, 0.93f, 0.16f, 1.33f, 0.46f)
                arcToRelative(1f, 1f, 0f, false, false, 1.2f, -1.6f)
                arcTo(4.18f, 4.18f, 0f, false, false, 21.5f, 11f)
                curveToRelative(-2.6f, 0f, -4.5f, 2.37f, -4.5f, 5f)
                reflectiveCurveToRelative(1.9f, 5f, 4.5f, 5f)
                curveToRelative(0.9f, 0f, 1.74f, -0.3f, 2.44f, -0.8f)
                arcToRelative(1f, 1f, 0f, true, false, -1.17f, -1.62f)
                curveToRelative(-0.38f, 0.27f, -0.81f, 0.42f, -1.27f, 0.42f)
                curveToRelative(-1.26f, 0f, -2.5f, -1.21f, -2.5f, -3f)
                close()
                moveTo(2f, 8.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 4f)
                horizontalLineToRelative(19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 30f, 8.5f)
                verticalLineToRelative(15f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 23.5f)
                verticalLineToRelative(-15f)
                close()
                moveTo(6.5f, 6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 8.5f)
                verticalLineToRelative(15f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 26f)
                horizontalLineToRelative(19f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-15f)
                arcTo(2.5f, 2.5f, 0f, false, false, 25.5f, 6f)
                horizontalLineToRelative(-19f)
                close()
            }
        }.build()
        return _ClosedCaption32!!
    }

@Suppress("ObjectPropertyName")
private var _ClosedCaption32: ImageVector? = null
