package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Pants: ImageVector
    get() {
        if (_Pants != null) {
            return _Pants!!
        }
        _Pants = ImageVector.Builder(
            name = "Pants",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(227.85f, 213.52f)
                lineToRelative(-22f, -176f)
                arcTo(20f, 20f, 0f, false, false, 186f, 20f)
                horizontalLineTo(70f)
                arcTo(20f, 20f, 0f, false, false, 50.15f, 37.52f)
                lineToRelative(-22f, 176f)
                arcTo(20f, 20f, 0f, false, false, 48f, 236f)
                horizontalLineTo(88.69f)
                arcTo(19.94f, 19.94f, 0f, false, false, 108.07f, 221f)
                lineToRelative(19.93f, -77f)
                lineToRelative(19.91f, 76.94f)
                arcTo(20f, 20f, 0f, false, false, 167.31f, 236f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 19.85f, -22.48f)
                close()
                moveTo(190f, 104.23f)
                arcTo(28.05f, 28.05f, 0f, false, true, 176.29f, 84f)
                horizontalLineToRelative(11.18f)
                close()
                moveTo(182.47f, 44f)
                lineToRelative(2f, 16f)
                horizontalLineTo(71.53f)
                lineToRelative(2f, -16f)
                close()
                moveTo(68.53f, 84f)
                horizontalLineTo(79.71f)
                arcTo(28f, 28f, 0f, false, true, 66f, 104.22f)
                close()
                moveTo(85.6f, 212f)
                horizontalLineTo(52.53f)
                lineToRelative(10.14f, -81.11f)
                arcTo(52.1f, 52.1f, 0f, false, false, 103.83f, 84f)
                horizontalLineTo(116f)
                verticalLineTo(94.47f)
                close()
                moveToRelative(84.81f, 0f)
                lineTo(140f, 94.47f)
                verticalLineTo(84f)
                horizontalLineToRelative(12.17f)
                arcToRelative(52.09f, 52.09f, 0f, false, false, 41.16f, 46.88f)
                lineTo(203.47f, 212f)
                close()
            }
        }.build()
        return _Pants!!
    }

@Suppress("ObjectPropertyName")
private var _Pants: ImageVector? = null
