package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.InkingTool20: ImageVector
    get() {
        if (_InkingTool20 != null) {
            return _InkingTool20!!
        }
        _InkingTool20 = ImageVector.Builder(
            name = "InkingTool20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.52f, 15f)
                arcToRelative(6.2f, 6.2f, 0f, false, false, -0.02f, 0.5f)
                curveToRelative(0f, 0.58f, 0.07f, 1.16f, 0.27f, 1.62f)
                curveToRelative(0.21f, 0.47f, 0.6f, 0.88f, 1.23f, 0.88f)
                reflectiveCurveToRelative(1.02f, -0.41f, 1.23f, -0.88f)
                curveToRelative(0.2f, -0.46f, 0.27f, -1.04f, 0.27f, -1.62f)
                curveToRelative(0f, -0.17f, 0f, -0.34f, -0.02f, -0.5f)
                horizontalLineTo(8.52f)
                close()
                moveTo(2.5f, 5.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(14f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(4f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                close()
                moveTo(4.75f, 8f)
                lineToRelative(2.72f, 5.45f)
                arcToRelative(1f, 1f, 0f, false, false, 0.9f, 0.55f)
                horizontalLineToRelative(3.26f)
                arcToRelative(1f, 1f, 0f, false, false, 0.9f, -0.55f)
                lineTo(15.25f, 8f)
                horizontalLineTo(4.75f)
                close()
            }
        }.build()
        return _InkingTool20!!
    }

@Suppress("ObjectPropertyName")
private var _InkingTool20: ImageVector? = null
