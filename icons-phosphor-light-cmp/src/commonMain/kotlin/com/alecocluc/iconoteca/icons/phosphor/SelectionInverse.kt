package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SelectionInverse: ImageVector
    get() {
        if (_SelectionInverse != null) {
            return _SelectionInverse!!
        }
        _SelectionInverse = ImageVector.Builder(
            name = "SelectionInverse",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(150f, 216f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(32f)
                arcTo(6f, 6f, 0f, false, true, 150f, 216f)
                close()
                moveTo(40f, 150f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(32f)
                arcTo(6f, 6f, 0f, false, false, 40f, 150f)
                close()
                moveToRelative(32f, 60f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(24f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(222f, 48f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(17.51f)
                lineTo(46f, 54.48f)
                verticalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, true, 48f, 34f)
                horizontalLineTo(208f)
                arcTo(14f, 14f, 0f, false, true, 222f, 48f)
                close()
                moveToRelative(-14f, -2f)
                horizontalLineTo(54.49f)
                lineTo(210f, 201.52f)
                verticalLineTo(48f)
                arcTo(2f, 2f, 0f, false, false, 208f, 46f)
                close()
            }
        }.build()
        return _SelectionInverse!!
    }

@Suppress("ObjectPropertyName")
private var _SelectionInverse: ImageVector? = null
