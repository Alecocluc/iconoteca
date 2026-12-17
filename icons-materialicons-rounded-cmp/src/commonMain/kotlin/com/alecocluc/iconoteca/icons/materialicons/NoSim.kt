package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.NoSim: ImageVector
    get() {
        if (_NoSim != null) {
            return _NoSim!!
        }
        _NoSim = ImageVector.Builder(
            name = "NoSim",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.09f, 4.44f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(2.03f, 2.03f)
                lineToRelative(-0.12f, 0.13f)
                verticalLineTo(19f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(10f)
                curveToRelative(0.35f, 0f, 0.68f, -0.1f, 0.97f, -0.26f)
                lineToRelative(1.17f, 1.17f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(4.5f, 4.44f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                close()
                moveTo(19f, 16.11f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-6.99f)
                lineTo(7.95f, 5.06f)
                lineTo(19f, 16.11f)
                close()
            }
        }.build()
        return _NoSim!!
    }

@Suppress("ObjectPropertyName")
private var _NoSim: ImageVector? = null
