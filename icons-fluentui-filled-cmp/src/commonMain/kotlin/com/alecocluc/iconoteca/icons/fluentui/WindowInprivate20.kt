package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WindowInprivate20: ImageVector
    get() {
        if (_WindowInprivate20 != null) {
            return _WindowInprivate20!!
        }
        _WindowInprivate20 = ImageVector.Builder(
            name = "WindowInprivate20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(9f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(10f, 3f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(-1.29f)
                lineToRelative(1.14f, -1.15f)
                curveToRelative(0.1f, 0.2f, 0.15f, 0.42f, 0.15f, 0.65f)
                close()
                moveToRelative(-0.85f, -1.35f)
                lineTo(12.8f, 6.5f)
                horizontalLineTo(9.97f)
                lineToRelative(2f, -2f)
                horizontalLineTo(14f)
                curveToRelative(0.23f, 0f, 0.45f, 0.05f, 0.65f, 0.15f)
                close()
                moveToRelative(-4.1f, -0.15f)
                lineToRelative(-2f, 2f)
                horizontalLineTo(5.72f)
                lineToRelative(2f, -2f)
                horizontalLineToRelative(2.83f)
                close()
                moveToRelative(-4.24f, 0f)
                lineTo(4.5f, 6.31f)
                verticalLineTo(6f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(0.31f)
                close()
                moveTo(7.05f, 8f)
                lineTo(4.5f, 10.55f)
                verticalLineTo(8f)
                horizontalLineToRelative(2.55f)
                close()
                moveTo(4.5f, 11.97f)
                lineTo(8.47f, 8f)
                horizontalLineToRelative(2.83f)
                lineToRelative(-6.65f, 6.65f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4.5f, 14f)
                verticalLineToRelative(-2.03f)
                close()
                moveTo(12.7f, 8f)
                horizontalLineToRelative(2.8f)
                verticalLineToRelative(0.04f)
                lineTo(8.04f, 15.5f)
                horizontalLineTo(6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.64f, -0.15f)
                lineTo(12.7f, 8f)
                close()
                moveToRelative(2.8f, 1.45f)
                verticalLineToRelative(2.83f)
                lineToRelative(-3.22f, 3.22f)
                horizontalLineTo(9.45f)
                lineToRelative(6.05f, -6.05f)
                close()
                moveToRelative(0f, 4.24f)
                verticalLineTo(14f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-0.3f)
                lineToRelative(1.8f, -1.8f)
                close()
            }
        }.build()
        return _WindowInprivate20!!
    }

@Suppress("ObjectPropertyName")
private var _WindowInprivate20: ImageVector? = null
