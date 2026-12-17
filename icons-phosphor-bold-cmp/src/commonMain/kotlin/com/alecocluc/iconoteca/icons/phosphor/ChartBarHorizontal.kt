package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ChartBarHorizontal: ImageVector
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
            ) {
                moveTo(216f, 92f)
                horizontalLineTo(180f)
                verticalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(52f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(84f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(164f)
                horizontalLineToRelative(68f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(104f)
                arcTo(12f, 12f, 0f, false, false, 216f, 92f)
                close()
                moveTo(156f, 68f)
                verticalLineTo(92f)
                horizontalLineTo(52f)
                verticalLineTo(68f)
                close()
                moveTo(124f, 188f)
                horizontalLineTo(52f)
                verticalLineTo(164f)
                horizontalLineToRelative(72f)
                close()
                moveToRelative(80f, -48f)
                horizontalLineTo(52f)
                verticalLineTo(116f)
                horizontalLineTo(204f)
                close()
            }
        }.build()
        return _ChartBarHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _ChartBarHorizontal: ImageVector? = null
