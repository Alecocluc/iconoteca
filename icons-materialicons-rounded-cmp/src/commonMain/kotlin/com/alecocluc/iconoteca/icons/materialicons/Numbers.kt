package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Numbers: ImageVector
    get() {
        if (_Numbers != null) {
            return _Numbers!!
        }
        _Numbers = ImageVector.Builder(
            name = "Numbers",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(20.68f, 9.27f)
                lineToRelative(0.01f, -0.06f)
                arcTo(0.961f, 0.961f, 0f, false, false, 19.76f, 8f)
                horizontalLineTo(17f)
                lineToRelative(0.7f, -2.79f)
                arcTo(0.972f, 0.972f, 0f, false, false, 16.76f, 4f)
                curveToRelative(-0.45f, 0f, -0.83f, 0.3f, -0.94f, 0.73f)
                lineTo(15f, 8f)
                horizontalLineToRelative(-4f)
                lineToRelative(0.7f, -2.79f)
                arcTo(0.972f, 0.972f, 0f, false, false, 10.76f, 4f)
                curveToRelative(-0.45f, 0f, -0.83f, 0.3f, -0.94f, 0.73f)
                lineTo(9f, 8f)
                horizontalLineTo(5.76f)
                curveToRelative(-0.45f, 0f, -0.84f, 0.3f, -0.94f, 0.73f)
                lineToRelative(-0.02f, 0.06f)
                curveToRelative(-0.15f, 0.62f, 0.31f, 1.21f, 0.94f, 1.21f)
                horizontalLineTo(8.5f)
                lineToRelative(-1f, 4f)
                horizontalLineTo(4.26f)
                curveToRelative(-0.45f, 0f, -0.83f, 0.3f, -0.94f, 0.73f)
                lineToRelative(-0.02f, 0.06f)
                curveToRelative(-0.15f, 0.62f, 0.31f, 1.21f, 0.94f, 1.21f)
                horizontalLineTo(7f)
                lineToRelative(-0.7f, 2.79f)
                curveToRelative(-0.15f, 0.62f, 0.31f, 1.21f, 0.94f, 1.21f)
                curveToRelative(0.45f, 0f, 0.83f, -0.3f, 0.94f, -0.73f)
                lineTo(9f, 16f)
                horizontalLineToRelative(4f)
                lineToRelative(-0.7f, 2.79f)
                curveToRelative(-0.15f, 0.62f, 0.31f, 1.21f, 0.94f, 1.21f)
                curveToRelative(0.45f, 0f, 0.83f, -0.3f, 0.94f, -0.73f)
                lineTo(15f, 16f)
                horizontalLineToRelative(3.24f)
                curveToRelative(0.45f, 0f, 0.83f, -0.3f, 0.94f, -0.73f)
                lineToRelative(0.01f, -0.06f)
                arcToRelative(0.976f, 0.976f, 0f, false, false, -0.94f, -1.21f)
                horizontalLineTo(15.5f)
                lineToRelative(1f, -4f)
                horizontalLineToRelative(3.24f)
                curveToRelative(0.45f, 0f, 0.84f, -0.3f, 0.94f, -0.73f)
                close()
                moveTo(13.5f, 14f)
                horizontalLineToRelative(-4f)
                lineToRelative(1f, -4f)
                horizontalLineToRelative(4f)
                lineToRelative(-1f, 4f)
                close()
            }
        }.build()
        return _Numbers!!
    }

@Suppress("ObjectPropertyName")
private var _Numbers: ImageVector? = null
