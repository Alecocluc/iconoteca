package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ChartBarHorizontal: ImageVector
    get() {
        if (_ChartBarHorizontal != null) {
            return _ChartBarHorizontal!!
        }
        _ChartBarHorizontal = ImageVector.Builder(
            name = "ChartBarHorizontal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 104f)
                verticalLineToRelative(48f)
                horizontalLineTo(40f)
                verticalLineTo(104f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 96f)
                horizontalLineTo(176f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(48f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(160f)
                horizontalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(104f)
                arcTo(8f, 8f, 0f, false, false, 216f, 96f)
                close()
                moveTo(160f, 64f)
                verticalLineTo(96f)
                horizontalLineTo(48f)
                verticalLineTo(64f)
                close()
                moveTo(128f, 192f)
                horizontalLineTo(48f)
                verticalLineTo(160f)
                horizontalLineToRelative(80f)
                close()
                moveToRelative(80f, -48f)
                horizontalLineTo(48f)
                verticalLineTo(112f)
                horizontalLineTo(208f)
                close()
            }
        }.build()
        return _ChartBarHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _ChartBarHorizontal: ImageVector? = null
