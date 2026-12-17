package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.HouseLine: ImageVector
    get() {
        if (_HouseLine != null) {
            return _HouseLine!!
        }
        _HouseLine = ImageVector.Builder(
            name = "HouseLine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 210f)
                horizontalLineTo(222f)
                verticalLineTo(115.55f)
                arcToRelative(14.06f, 14.06f, 0f, false, false, -4.53f, -10.32f)
                lineToRelative(-80f, -75.49f)
                lineToRelative(-0.09f, -0.08f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, -18.83f, 0f)
                lineToRelative(-0.09f, 0.08f)
                lineToRelative(-80f, 75.5f)
                arcTo(14f, 14f, 0f, false, false, 34f, 115.55f)
                verticalLineTo(210f)
                horizontalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(240f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(46f, 115.55f)
                arcToRelative(2f, 2f, 0f, false, true, 0.65f, -1.48f)
                lineToRelative(0.09f, -0.08f)
                lineToRelative(79.94f, -75.48f)
                arcToRelative(2f, 2f, 0f, false, true, 2.63f, 0f)
                lineTo(209.26f, 114f)
                lineToRelative(0.08f, 0.08f)
                arcToRelative(2f, 2f, 0f, false, true, 0.66f, 1.48f)
                verticalLineTo(210f)
                horizontalLineTo(158f)
                verticalLineTo(160f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(112f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, 14f)
                verticalLineToRelative(50f)
                horizontalLineTo(46f)
                close()
                moveTo(146f, 210f)
                horizontalLineTo(110f)
                verticalLineTo(160f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(32f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _HouseLine!!
    }

@Suppress("ObjectPropertyName")
private var _HouseLine: ImageVector? = null
