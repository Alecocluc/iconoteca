package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DataTrending20: ImageVector
    get() {
        if (_DataTrending20 != null) {
            return _DataTrending20!!
        }
        _DataTrending20 = ImageVector.Builder(
            name = "DataTrending20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-13f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 15.5f)
                verticalLineToRelative(-13f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(12f, 5.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(6.7f)
                lineToRelative(-4.65f, 4.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineTo(9f, 9.71f)
                lineToRelative(-3.15f, 3.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(3.5f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0f)
                lineTo(11f, 10.29f)
                lineTo(15.3f, 6f)
                horizontalLineToRelative(-2.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _DataTrending20!!
    }

@Suppress("ObjectPropertyName")
private var _DataTrending20: ImageVector? = null
