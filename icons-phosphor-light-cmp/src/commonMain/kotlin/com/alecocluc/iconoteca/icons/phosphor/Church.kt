package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Church: ImageVector
    get() {
        if (_Church != null) {
            return _Church!!
        }
        _Church = ImageVector.Builder(
            name = "Church",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(227.09f, 146.86f)
                lineTo(190f, 124.6f)
                verticalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, false, -3f, -5.21f)
                lineTo(134f, 68.52f)
                verticalLineTo(46f)
                horizontalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(134f)
                verticalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(34f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(18f)
                verticalLineTo(68.52f)
                lineTo(69f, 98.79f)
                arcTo(6f, 6f, 0f, false, false, 66f, 104f)
                verticalLineToRelative(20.6f)
                lineTo(28.91f, 146.86f)
                arcTo(6f, 6f, 0f, false, false, 26f, 152f)
                verticalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(168f)
                arcToRelative(10f, 10f, 0f, false, true, 20f, 0f)
                verticalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(152f)
                arcTo(6f, 6f, 0f, false, false, 227.09f, 146.86f)
                close()
                moveTo(38f, 155.4f)
                lineToRelative(28f, -16.8f)
                verticalLineTo(210f)
                horizontalLineTo(38f)
                close()
                moveToRelative(90f, -9.4f)
                arcToRelative(22f, 22f, 0f, false, false, -22f, 22f)
                verticalLineToRelative(42f)
                horizontalLineTo(78f)
                verticalLineTo(107.48f)
                lineToRelative(50f, -28.57f)
                lineToRelative(50f, 28.57f)
                verticalLineTo(210f)
                horizontalLineTo(150f)
                verticalLineTo(168f)
                arcTo(22f, 22f, 0f, false, false, 128f, 146f)
                close()
                moveToRelative(90f, 64f)
                horizontalLineTo(190f)
                verticalLineTo(138.6f)
                lineToRelative(28f, 16.8f)
                close()
            }
        }.build()
        return _Church!!
    }

@Suppress("ObjectPropertyName")
private var _Church: ImageVector? = null
