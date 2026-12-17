package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.DesignServices: ImageVector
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
                moveToRelative(21.79f, 17.06f)
                lineToRelative(-5.55f, -5.55f)
                lineToRelative(1.57f, -1.57f)
                lineToRelative(-3.75f, -3.75f)
                lineToRelative(-1.57f, 1.57f)
                lineToRelative(-5.55f, -5.55f)
                lineToRelative(-4.73f, 4.73f)
                lineToRelative(5.55f, 5.55f)
                lineTo(3f, 17.25f)
                verticalLineTo(21f)
                horizontalLineToRelative(3.75f)
                lineToRelative(4.76f, -4.76f)
                lineToRelative(5.55f, 5.55f)
                lineToRelative(4.73f, -4.73f)
                close()
                moveTo(9.18f, 11.07f)
                lineTo(5.04f, 6.94f)
                lineToRelative(1.9f, -1.9f)
                lineToRelative(1.27f, 1.27f)
                lineTo(7.02f, 7.5f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(1.19f, -1.19f)
                lineToRelative(1.45f, 1.45f)
                lineToRelative(-1.89f, 1.9f)
                close()
                moveToRelative(3.75f, 3.75f)
                lineToRelative(1.9f, -1.9f)
                lineToRelative(1.45f, 1.45f)
                lineToRelative(-1.19f, 1.19f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(1.19f, -1.19f)
                lineToRelative(1.27f, 1.27f)
                lineToRelative(-1.9f, 1.9f)
                lineToRelative(-4.13f, -4.13f)
                close()
                moveToRelative(2.203f, -9.697f)
                lineToRelative(2.538f, -2.539f)
                lineToRelative(3.748f, 3.748f)
                lineToRelative(-2.538f, 2.539f)
                close()
            }
        }.build()
        return _DesignServices!!
    }

@Suppress("ObjectPropertyName")
private var _DesignServices: ImageVector? = null
