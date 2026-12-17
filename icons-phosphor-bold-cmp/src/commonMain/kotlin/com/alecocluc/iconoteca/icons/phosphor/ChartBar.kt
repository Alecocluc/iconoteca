package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ChartBar: ImageVector
    get() {
        if (_ChartBar != null) {
            return _ChartBar!!
        }
        _ChartBar = ImageVector.Builder(
            name = "ChartBar",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 196f)
                horizontalLineToRelative(-4f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineTo(76f)
                horizontalLineTo(96f)
                arcTo(12f, 12f, 0f, false, false, 84f, 88f)
                verticalLineToRelative(36f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(60f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(164f, 52f)
                horizontalLineToRelative(32f)
                verticalLineTo(196f)
                horizontalLineTo(164f)
                close()
                moveToRelative(-56f, 48f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(96f)
                horizontalLineTo(108f)
                close()
                moveTo(60f, 148f)
                horizontalLineTo(84f)
                verticalLineToRelative(48f)
                horizontalLineTo(60f)
                close()
            }
        }.build()
        return _ChartBar!!
    }

@Suppress("ObjectPropertyName")
private var _ChartBar: ImageVector? = null
