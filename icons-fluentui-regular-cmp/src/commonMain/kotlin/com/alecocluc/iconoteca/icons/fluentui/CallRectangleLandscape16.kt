package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CallRectangleLandscape16: ImageVector
    get() {
        if (_CallRectangleLandscape16 != null) {
            return _CallRectangleLandscape16!!
        }
        _CallRectangleLandscape16 = ImageVector.Builder(
            name = "CallRectangleLandscape16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 5.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3.5f, 13f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 3f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(2f, 5.5f)
                curveTo(2f, 4.67f, 2.67f, 4f, 3.5f, 4f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-9f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 10.5f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(3.3f, 1.07f)
                arcTo(6.17f, 6.17f, 0f, false, true, 8f, 6f)
                curveToRelative(1.03f, 0f, 1.98f, 0.2f, 2.7f, 0.57f)
                curveToRelative(0.69f, 0.34f, 1.3f, 0.9f, 1.3f, 1.68f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, -1.14f, 1f)
                lineToRelative(-0.83f, -0.12f)
                arcToRelative(1f, 1f, 0f, false, true, -0.84f, -0.81f)
                lineToRelative(-0.12f, -0.67f)
                curveTo(9.04f, 8.29f, 9f, 8.25f, 9f, 8.25f)
                curveTo(8.82f, 8.15f, 8.49f, 8f, 8f, 8f)
                reflectiveCurveToRelative(-0.82f, 0.14f, -1f, 0.25f)
                curveToRelative(0f, 0f, -0.04f, 0.04f, -0.07f, 0.15f)
                lineToRelative(-0.12f, 0.67f)
                arcToRelative(1f, 1f, 0f, false, true, -0.84f, 0.8f)
                lineToRelative(-0.83f, 0.12f)
                arcTo(1f, 1f, 0f, false, true, 4f, 9f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.77f, 0.61f, -1.34f, 1.3f, -1.68f)
                close()
            }
        }.build()
        return _CallRectangleLandscape16!!
    }

@Suppress("ObjectPropertyName")
private var _CallRectangleLandscape16: ImageVector? = null
