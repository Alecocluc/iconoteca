package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ColumnEdit24: ImageVector
    get() {
        if (_ColumnEdit24 != null) {
            return _ColumnEdit24!!
        }
        _ColumnEdit24 = ImageVector.Builder(
            name = "ColumnEdit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.25f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(0.5f)
                curveTo(4.44f, 4.5f, 5f, 5.06f, 5f, 5.75f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.75f, -2.75f)
                verticalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 3.75f, 3f)
                horizontalLineToRelative(-0.5f)
                close()
                moveTo(8f, 5.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 10.75f, 3f)
                horizontalLineToRelative(2.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 16f, 5.75f)
                verticalLineToRelative(8.6f)
                lineToRelative(-3.51f, 3.51f)
                curveToRelative(-0.47f, 0.48f, -0.8f, 1.07f, -0.97f, 1.72f)
                lineTo(11.17f, 21f)
                horizontalLineToRelative(-0.42f)
                arcTo(2.75f, 2.75f, 0f, false, true, 8f, 18.25f)
                verticalLineTo(5.75f)
                close()
                moveToRelative(11f, 5.73f)
                verticalLineTo(5.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -2.75f, 2.75f)
                verticalLineToRelative(7.1f)
                lineToRelative(0.9f, -0.89f)
                curveToRelative(0.18f, -0.18f, 0.38f, -0.34f, 0.6f, -0.48f)
                close()
                moveToRelative(0.1f, 1.19f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.35f, 0.35f, -0.6f, 0.78f, -0.7f, 1.25f)
                lineToRelative(-0.47f, 1.83f)
                curveToRelative(-0.2f, 0.8f, 0.53f, 1.52f, 1.32f, 1.32f)
                lineToRelative(1.83f, -0.46f)
                curveToRelative(0.47f, -0.12f, 0.9f, -0.36f, 1.25f, -0.7f)
                lineToRelative(5.9f, -5.9f)
                arcToRelative(2.29f, 2.29f, 0f, false, false, -3.23f, -3.24f)
                close()
            }
        }.build()
        return _ColumnEdit24!!
    }

@Suppress("ObjectPropertyName")
private var _ColumnEdit24: ImageVector? = null
