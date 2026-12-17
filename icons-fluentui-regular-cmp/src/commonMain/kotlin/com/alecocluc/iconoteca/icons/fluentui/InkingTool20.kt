package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.InkingTool20: ImageVector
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
                moveTo(3.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(3f)
                curveTo(2.5f, 6.33f, 3.17f, 7f, 4f, 7f)
                horizontalLineToRelative(0.2f)
                lineToRelative(3.58f, 7.17f)
                curveToRelative(0.16f, 0.33f, 0.43f, 0.57f, 0.75f, 0.71f)
                curveToRelative(-0.05f, 0.66f, -0.03f, 1.31f, 0.1f, 1.83f)
                curveToRelative(0.1f, 0.33f, 0.23f, 0.64f, 0.45f, 0.88f)
                curveToRelative(0.23f, 0.25f, 0.54f, 0.41f, 0.92f, 0.41f)
                reflectiveCurveToRelative(0.7f, -0.16f, 0.93f, -0.41f)
                curveToRelative(0.22f, -0.24f, 0.35f, -0.55f, 0.43f, -0.88f)
                curveToRelative(0.14f, -0.52f, 0.17f, -1.17f, 0.11f, -1.83f)
                curveToRelative(0.32f, -0.14f, 0.6f, -0.39f, 0.75f, -0.7f)
                lineTo(15.81f, 7f)
                horizontalLineTo(16f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                close()
                moveTo(5.3f, 7f)
                horizontalLineToRelative(9.4f)
                lineToRelative(-3.37f, 6.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.45f, 0.28f)
                horizontalLineTo(9.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.45f, -0.28f)
                lineTo(5.31f, 7f)
                close()
                moveToRelative(4.22f, 8f)
                horizontalLineToRelative(0.96f)
                curveToRelative(0.04f, 0.58f, 0.01f, 1.09f, -0.08f, 1.46f)
                curveToRelative(-0.06f, 0.23f, -0.14f, 0.38f, -0.21f, 0.45f)
                arcTo(0.23f, 0.23f, 0f, false, true, 10f, 17f)
                arcToRelative(0.23f, 0.23f, 0f, false, true, -0.18f, -0.09f)
                arcToRelative(1.09f, 1.09f, 0f, false, true, -0.21f, -0.45f)
                curveToRelative(-0.1f, -0.37f, -0.13f, -0.88f, -0.09f, -1.46f)
                close()
            }
        }.build()
        return _InkingTool20!!
    }

@Suppress("ObjectPropertyName")
private var _InkingTool20: ImageVector? = null
