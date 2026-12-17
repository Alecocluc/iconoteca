package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Ribbon12: ImageVector
    get() {
        if (_Ribbon12 != null) {
            return _Ribbon12!!
        }
        _Ribbon12 = ImageVector.Builder(
            name = "Ribbon12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 4.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveTo(6f, 1f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -2f, 6.37f)
                verticalLineToRelative(3.13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.78f, 0.42f)
                lineTo(6f, 10.1f)
                lineToRelative(1.22f, 0.82f)
                arcTo(0.5f, 0.5f, 0f, false, false, 8f, 10.5f)
                verticalLineTo(7.37f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6f, 1f)
                close()
                moveToRelative(1f, 6.86f)
                verticalLineToRelative(1.7f)
                lineToRelative(-0.72f, -0.48f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.56f, 0f)
                lineTo(5f, 9.57f)
                verticalLineTo(7.86f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 2f, 0f)
                close()
            }
        }.build()
        return _Ribbon12!!
    }

@Suppress("ObjectPropertyName")
private var _Ribbon12: ImageVector? = null
