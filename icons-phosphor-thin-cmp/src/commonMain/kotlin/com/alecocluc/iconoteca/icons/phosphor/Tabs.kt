package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Tabs: ImageVector
    get() {
        if (_Tabs != null) {
            return _Tabs!!
        }
        _Tabs = ImageVector.Builder(
            name = "Tabs",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(251.81f, 166.86f)
                horizontalLineToRelative(0f)
                lineToRelative(-22.29f, -74.3f)
                arcTo(11.92f, 11.92f, 0f, false, false, 218.05f, 84f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(10.05f)
                arcToRelative(4f, 4f, 0f, false, true, 3.83f, 2.85f)
                lineTo(242.62f, 164f)
                horizontalLineTo(203f)
                lineTo(181.54f, 92.55f)
                arcTo(11.92f, 11.92f, 0f, false, false, 170.05f, 84f)
                horizontalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(10.05f)
                arcToRelative(4f, 4f, 0f, false, true, 3.83f, 2.85f)
                lineTo(194.62f, 164f)
                horizontalLineTo(155f)
                lineTo(133.54f, 92.55f)
                arcTo(11.92f, 11.92f, 0f, false, false, 122.05f, 84f)
                horizontalLineTo(38f)
                arcToRelative(11.92f, 11.92f, 0f, false, false, -11.49f, 8.55f)
                lineTo(4.17f, 166.85f)
                curveToRelative(0f, 0.06f, 0f, 0.12f, 0f, 0.17f)
                arcTo(4f, 4f, 0f, false, false, 8f, 172f)
                horizontalLineTo(248f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                arcTo(3.89f, 3.89f, 0f, false, false, 251.81f, 166.86f)
                close()
                moveToRelative(-217.69f, -72f)
                arcTo(4f, 4f, 0f, false, true, 38f, 92f)
                horizontalLineToRelative(84.1f)
                arcToRelative(4f, 4f, 0f, false, true, 3.83f, 2.85f)
                lineTo(146.62f, 164f)
                horizontalLineTo(13.38f)
                close()
            }
        }.build()
        return _Tabs!!
    }

@Suppress("ObjectPropertyName")
private var _Tabs: ImageVector? = null
