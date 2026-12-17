package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.DesignServices: ImageVector
    get() {
        if (_DesignServices != null) {
            return _DesignServices!!
        }
        _DesignServices = ImageVector.Builder(
            name = "DesignServices",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.97f, 7.27f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineToRelative(-2.83f, -2.83f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineToRelative(-4.49f, 4.49f)
                lineToRelative(-3.89f, -3.89f)
                curveToRelative(-0.78f, -0.78f, -2.05f, -0.78f, -2.83f, 0f)
                lineToRelative(-1.9f, 1.9f)
                curveToRelative(-0.78f, 0.78f, -0.78f, 2.05f, 0f, 2.83f)
                lineToRelative(3.89f, 3.89f)
                lineTo(3f, 16.76f)
                verticalLineTo(21f)
                horizontalLineToRelative(4.24f)
                lineToRelative(4.52f, -4.52f)
                lineToRelative(3.89f, 3.89f)
                curveToRelative(0.95f, 0.95f, 2.23f, 0.6f, 2.83f, 0f)
                lineToRelative(1.9f, -1.9f)
                curveToRelative(0.78f, -0.78f, 0.78f, -2.05f, 0f, -2.83f)
                lineToRelative(-3.89f, -3.89f)
                lineToRelative(4.48f, -4.48f)
                close()
                moveTo(5.04f, 6.94f)
                lineToRelative(1.89f, -1.9f)
                lineTo(8.2f, 6.31f)
                lineTo(7.02f, 7.5f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(1.19f, -1.19f)
                lineToRelative(1.2f, 1.2f)
                lineToRelative(-1.9f, 1.9f)
                lineToRelative(-3.88f, -3.88f)
                close()
                moveToRelative(11.23f, 7.44f)
                lineToRelative(-1.19f, 1.19f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(1.19f, -1.19f)
                lineToRelative(1.27f, 1.27f)
                lineToRelative(-1.9f, 1.9f)
                lineToRelative(-3.89f, -3.89f)
                lineToRelative(1.9f, -1.9f)
                lineToRelative(1.21f, 1.21f)
                close()
                moveTo(6.41f, 19f)
                horizontalLineTo(5f)
                verticalLineToRelative(-1.41f)
                lineToRelative(9.61f, -9.61f)
                lineToRelative(1.3f, 1.3f)
                lineToRelative(0.11f, 0.11f)
                lineTo(6.41f, 19f)
                close()
                moveToRelative(9.61f, -12.44f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(-1.41f, 1.41f)
                lineToRelative(-1.41f, -1.41f)
                close()
            }
        }.build()
        return _DesignServices!!
    }

@Suppress("ObjectPropertyName")
private var _DesignServices: ImageVector? = null
