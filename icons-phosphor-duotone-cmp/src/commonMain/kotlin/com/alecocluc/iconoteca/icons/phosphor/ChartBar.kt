package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ChartBar: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 40f)
                verticalLineTo(208f)
                horizontalLineTo(152f)
                verticalLineTo(40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 200f)
                horizontalLineToRelative(-8f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(80f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(40f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(64f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(160f, 48f)
                horizontalLineToRelative(40f)
                verticalLineTo(200f)
                horizontalLineTo(160f)
                close()
                moveTo(104f, 96f)
                horizontalLineToRelative(40f)
                verticalLineTo(200f)
                horizontalLineTo(104f)
                close()
                moveTo(56f, 144f)
                horizontalLineTo(88f)
                verticalLineToRelative(56f)
                horizontalLineTo(56f)
                close()
            }
        }.build()
        return _ChartBar!!
    }

@Suppress("ObjectPropertyName")
private var _ChartBar: ImageVector? = null
