package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.NoCell: ImageVector
    get() {
        if (_NoCell != null) {
            return _NoCell!!
        }
        _NoCell = ImageVector.Builder(
            name = "NoCell",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(8.83f, 6f)
                lineToRelative(-3.7f, -3.7f)
                curveTo(5.42f, 1.55f, 6.15f, 1f, 7f, 1f)
                lineToRelative(10f, 0.01f)
                curveToRelative(1.1f, 0f, 2f, 0.89f, 2f, 1.99f)
                verticalLineToRelative(13.17f)
                lineToRelative(-2f, -2f)
                verticalLineTo(6f)
                horizontalLineTo(8.83f)
                close()
                moveToRelative(11.66f, 15.9f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, -1.41f, 0f)
                lineToRelative(-0.2f, -0.2f)
                curveToRelative(-0.3f, 0.75f, -1.03f, 1.3f, -1.88f, 1.3f)
                horizontalLineTo(7f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineTo(7.83f)
                lineToRelative(-2.9f, -2.9f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, -1.41f)
                lineToRelative(16.97f, 16.97f)
                curveToRelative(0.4f, 0.39f, 0.4f, 1.02f, 0.01f, 1.41f)
                close()
                moveTo(15.17f, 18f)
                lineTo(7f, 9.83f)
                verticalLineTo(18f)
                horizontalLineToRelative(8.17f)
                close()
            }
        }.build()
        return _NoCell!!
    }

@Suppress("ObjectPropertyName")
private var _NoCell: ImageVector? = null
