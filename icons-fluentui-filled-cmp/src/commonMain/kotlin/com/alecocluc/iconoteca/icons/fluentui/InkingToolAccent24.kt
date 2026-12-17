package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.InkingToolAccent24: ImageVector
    get() {
        if (_InkingToolAccent24 != null) {
            return _InkingToolAccent24!!
        }
        _InkingToolAccent24 = ImageVector.Builder(
            name = "InkingToolAccent24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 7f)
                horizontalLineToRelative(16.25f)
                curveToRelative(0.12f, 0f, 0.22f, -0.08f, 0.24f, -0.2f)
                lineToRelative(0.01f, -0.05f)
                verticalLineTo(3f)
                horizontalLineTo(3.75f)
                verticalLineToRelative(3.75f)
                curveToRelative(0f, 0.12f, 0.08f, 0.22f, 0.2f, 0.24f)
                lineTo(4f, 7f)
                close()
                moveToRelative(7.98f, 6.95f)
                lineTo(14.62f, 8f)
                lineToRelative(0.88f, -0.5f)
                lineToRelative(0.76f, 0.5f)
                lineToRelative(-2.91f, 6.55f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.37f, -0.6f)
                close()
                moveTo(13f, 19f)
                curveToRelative(0f, 1.1f, -0.45f, 2f, -1f, 2f)
                reflectiveCurveToRelative(-1f, -0.9f, -1f, -2f)
                reflectiveCurveToRelative(0.45f, -2f, 1f, -2f)
                reflectiveCurveToRelative(1f, 0.9f, 1f, 2f)
                close()
            }
        }.build()
        return _InkingToolAccent24!!
    }

@Suppress("ObjectPropertyName")
private var _InkingToolAccent24: ImageVector? = null
