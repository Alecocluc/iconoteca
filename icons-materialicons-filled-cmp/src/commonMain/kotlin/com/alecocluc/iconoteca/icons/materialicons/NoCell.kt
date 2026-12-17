package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.NoCell: ImageVector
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
                moveToRelative(10.95f, 16.61f)
                lineToRelative(-0.91f, -0.91f)
                curveToRelative(-0.29f, 0.75f, -1.02f, 1.3f, -1.87f, 1.3f)
                horizontalLineTo(7f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineTo(7.83f)
                lineTo(1.39f, 4.22f)
                lineTo(2.8f, 2.81f)
                lineToRelative(18.38f, 18.38f)
                lineToRelative(-1.4f, 1.42f)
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
