package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Glasses48: ImageVector
    get() {
        if (_Glasses48 != null) {
            return _Glasses48!!
        }
        _Glasses48 = ImageVector.Builder(
            name = "Glasses48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.53f, 13.06f)
                curveToRelative(0.33f, -0.36f, 0.8f, -0.56f, 1.28f, -0.56f)
                horizontalLineToRelative(2.94f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-2.94f)
                curveToRelative(-1.18f, 0f, -2.31f, 0.5f, -3.12f, 1.36f)
                lineToRelative(-7.23f, 7.82f)
                arcTo(4.52f, 4.52f, 0f, false, false, 4f, 22.42f)
                verticalLineToRelative(7.08f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 6.5f, 6.5f)
                horizontalLineToRelative(5f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 6.5f, -6.5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(5f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 6.5f, 6.5f)
                horizontalLineToRelative(5f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 6.5f, -6.5f)
                verticalLineToRelative(-7.08f)
                arcToRelative(4.52f, 4.52f, 0f, false, false, -1.46f, -3.24f)
                lineToRelative(-7.23f, -7.82f)
                arcTo(4.25f, 4.25f, 0f, false, false, 32.19f, 10f)
                horizontalLineToRelative(-2.94f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(2.94f)
                curveToRelative(0.49f, 0f, 0.95f, 0.2f, 1.28f, 0.56f)
                lineTo(38.04f, 18f)
                horizontalLineTo(30.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.47f, 4f)
                horizontalLineToRelative(-4.06f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.47f, -4f)
                horizontalLineTo(9.96f)
                lineToRelative(4.57f, -4.94f)
                close()
            }
        }.build()
        return _Glasses48!!
    }

@Suppress("ObjectPropertyName")
private var _Glasses48: ImageVector? = null
