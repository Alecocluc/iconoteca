package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.BrowserUpdated: ImageVector
    get() {
        if (_BrowserUpdated != null) {
            return _BrowserUpdated!!
        }
        _BrowserUpdated = ImageVector.Builder(
            name = "BrowserUpdated",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 3f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(1.59f)
                curveToRelative(0.89f, 0f, 1.34f, 1.08f, 0.71f, 1.71f)
                lineToRelative(-2.59f, 2.59f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, -1.41f, 0f)
                lineToRelative(-2.59f, -2.59f)
                curveToRelative(-0.63f, -0.63f, -0.19f, -1.71f, 0.7f, -1.71f)
                horizontalLineTo(14f)
                verticalLineTo(4f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                close()
                moveTo(6f, 19.59f)
                curveToRelative(0f, 0.78f, 0.63f, 1.41f, 1.41f, 1.41f)
                horizontalLineToRelative(9.17f)
                curveToRelative(0.78f, 0f, 1.41f, -0.63f, 1.41f, -1.41f)
                curveToRelative(0f, -0.72f, -0.44f, -1.03f, -1f, -1.59f)
                horizontalLineToRelative(3f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(2f)
                horizontalLineTo(4f)
                verticalLineTo(5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(3f)
                curveToRelative(-0.55f, 0.55f, -1f, 0.87f, -1f, 1.59f)
                close()
            }
        }.build()
        return _BrowserUpdated!!
    }

@Suppress("ObjectPropertyName")
private var _BrowserUpdated: ImageVector? = null
