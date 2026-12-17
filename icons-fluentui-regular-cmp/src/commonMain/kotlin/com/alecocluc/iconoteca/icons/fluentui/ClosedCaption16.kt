package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ClosedCaption16: ImageVector
    get() {
        if (_ClosedCaption16 != null) {
            return _ClosedCaption16!!
        }
        _ClosedCaption16 = ImageVector.Builder(
            name = "ClosedCaption16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.18f, 5.7f)
                arcToRelative(1.8f, 1.8f, 0f, false, true, 2.07f, 0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                arcToRelative(0.8f, 0.8f, 0f, false, false, -0.93f, -0.15f)
                curveTo(9.34f, 6.74f, 9f, 7.14f, 9f, 8f)
                curveToRelative(0f, 0.86f, 0.34f, 1.26f, 0.62f, 1.4f)
                curveToRelative(0.3f, 0.15f, 0.68f, 0.1f, 0.93f, -0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                arcToRelative(1.8f, 1.8f, 0f, false, true, -2.07f, 0.35f)
                curveTo(8.46f, 9.94f, 8f, 9.14f, 8f, 8f)
                reflectiveCurveToRelative(0.46f, -1.94f, 1.18f, -2.3f)
                close()
                moveToRelative(-1.93f, 0.35f)
                arcToRelative(1.8f, 1.8f, 0f, false, false, -2.07f, -0.35f)
                curveTo(4.46f, 6.06f, 4f, 6.86f, 4f, 8f)
                reflectiveCurveToRelative(0.46f, 1.94f, 1.18f, 2.3f)
                curveToRelative(0.7f, 0.35f, 1.52f, 0.2f, 2.07f, -0.35f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, -0.93f, 0.15f)
                curveTo(5.34f, 9.26f, 5f, 8.86f, 5f, 8f)
                curveToRelative(0f, -0.86f, 0.34f, -1.26f, 0.62f, -1.4f)
                arcToRelative(0.8f, 0.8f, 0f, false, true, 0.93f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                close()
                moveTo(1f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 3f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 5.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 10.5f)
                verticalLineToRelative(-5f)
                close()
                moveTo(3.5f, 4f)
                curveTo(2.67f, 4f, 2f, 4.67f, 2f, 5.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                close()
            }
        }.build()
        return _ClosedCaption16!!
    }

@Suppress("ObjectPropertyName")
private var _ClosedCaption16: ImageVector? = null
