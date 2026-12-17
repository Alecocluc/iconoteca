package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Gurobi: ImageVector
    get() {
        if (_Gurobi != null) {
            return _Gurobi!!
        }
        _Gurobi = ImageVector.Builder(
            name = "Gurobi",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(11.036f, 0f)
                lineToRelative(7.032f, 1.359f)
                lineTo(24f, 18.37f)
                lineTo(18.37f, 24f)
                lineTo(0f, 17.635f)
                lineTo(1.805f, 5.952f)
                lineTo(11.036f, 0f)
                close()
                moveToRelative(12.389f, 18.239f)
                lineTo(17.887f, 2.36f)
                lineToRelative(-3.557f, 7.83f)
                lineToRelative(3.88f, 13.264f)
                lineToRelative(5.215f, -5.214f)
                close()
                moveToRelative(-5.822f, -16.46f)
                lineTo(11.138f, 0.528f)
                lineToRelative(-8.71f, 5.617f)
                lineToRelative(11.554f, 3.6f)
                lineToRelative(3.62f, -7.968f)
                close()
            }
        }.build()
        return _Gurobi!!
    }

@Suppress("ObjectPropertyName")
private var _Gurobi: ImageVector? = null
