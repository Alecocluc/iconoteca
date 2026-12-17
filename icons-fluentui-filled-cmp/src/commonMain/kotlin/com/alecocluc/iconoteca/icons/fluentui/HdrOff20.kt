package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HdrOff20: ImageVector
    get() {
        if (_HdrOff20 != null) {
            return _HdrOff20!!
        }
        _HdrOff20 = ImageVector.Builder(
            name = "HdrOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.41f, 1.42f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 6.75f)
                verticalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 16f)
                horizontalLineToRelative(10.54f)
                lineToRelative(1.86f, 1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveToRelative(8.38f, 9.8f)
                curveToRelative(-0.4f, 0.34f, -0.91f, 0.55f, -1.48f, 0.55f)
                horizontalLineTo(9.5f)
                arcTo(0.5f, 0.5f, 0f, false, true, 9f, 12f)
                verticalLineTo(9.7f)
                lineToRelative(1f, 1f)
                verticalLineToRelative(0.78f)
                curveToRelative(0.2f, -0.04f, 0.37f, -0.13f, 0.52f, -0.25f)
                lineToRelative(0.71f, 0.71f)
                close()
                moveTo(8f, 8.7f)
                verticalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-1.5f)
                horizontalLineTo(5f)
                verticalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(2f)
                verticalLineTo(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.06f, -0.23f)
                lineTo(8f, 8.7f)
                close()
                moveToRelative(4f, 1.04f)
                verticalLineToRelative(0.13f)
                lineToRelative(1f, 1f)
                verticalLineTo(8f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.87f, 2.72f)
                lineToRelative(0.6f, 1.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.94f, 0.36f)
                lineToRelative(-0.63f, -1.68f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.38f)
                lineToRelative(3.25f, 3.25f)
                curveToRelative(0.47f, -0.49f, 0.75f, -1.15f, 0.75f, -1.88f)
                verticalLineToRelative(-6.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 15.25f, 4f)
                horizontalLineTo(6.12f)
                lineToRelative(3.5f, 3.5f)
                horizontalLineToRelative(0.13f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                close()
                moveToRelative(2f, -0.25f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(14f)
                verticalLineToRelative(1f)
                close()
            }
        }.build()
        return _HdrOff20!!
    }

@Suppress("ObjectPropertyName")
private var _HdrOff20: ImageVector? = null
