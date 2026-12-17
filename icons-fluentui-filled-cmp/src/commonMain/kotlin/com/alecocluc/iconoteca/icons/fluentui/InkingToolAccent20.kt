package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.InkingToolAccent20: ImageVector
    get() {
        if (_InkingToolAccent20 != null) {
            return _InkingToolAccent20!!
        }
        _InkingToolAccent20 = ImageVector.Builder(
            name = "InkingToolAccent20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 6f)
                verticalLineTo(3f)
                horizontalLineTo(3f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(13f)
                arcTo(0.5f, 0.5f, 0f, false, false, 17f, 6f)
                close()
                moveToRelative(-4.55f, 1f)
                lineToRelative(-2.4f, 4.78f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.9f, 0.44f)
                lineTo(13.56f, 7f)
                lineTo(13f, 6.5f)
                lineToRelative(-0.55f, 0.5f)
                close()
                moveTo(10f, 17.5f)
                curveToRelative(0.55f, 0f, 1f, -0.67f, 1f, -1.5f)
                reflectiveCurveToRelative(-0.45f, -1.5f, -1f, -1.5f)
                reflectiveCurveToRelative(-1f, 0.67f, -1f, 1.5f)
                reflectiveCurveToRelative(0.45f, 1.5f, 1f, 1.5f)
                close()
            }
        }.build()
        return _InkingToolAccent20!!
    }

@Suppress("ObjectPropertyName")
private var _InkingToolAccent20: ImageVector? = null
