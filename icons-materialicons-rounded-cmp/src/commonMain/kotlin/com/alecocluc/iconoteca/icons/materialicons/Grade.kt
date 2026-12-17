package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Grade: ImageVector
    get() {
        if (_Grade != null) {
            return _Grade!!
        }
        _Grade = ImageVector.Builder(
            name = "Grade",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12f, 17.27f)
                lineToRelative(5.17f, 3.12f)
                curveToRelative(0.38f, 0.23f, 0.85f, -0.11f, 0.75f, -0.54f)
                lineToRelative(-1.37f, -5.88f)
                lineToRelative(4.56f, -3.95f)
                curveToRelative(0.33f, -0.29f, 0.16f, -0.84f, -0.29f, -0.88f)
                lineToRelative(-6.01f, -0.51f)
                lineToRelative(-2.35f, -5.54f)
                arcToRelative(0.498f, 0.498f, 0f, false, false, -0.92f, 0f)
                lineTo(9.19f, 8.63f)
                lineToRelative(-6.01f, 0.51f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.28f, 0.88f)
                lineToRelative(4.56f, 3.95f)
                lineToRelative(-1.37f, 5.88f)
                curveToRelative(-0.1f, 0.43f, 0.37f, 0.77f, 0.75f, 0.54f)
                lineTo(12f, 17.27f)
                close()
            }
        }.build()
        return _Grade!!
    }

@Suppress("ObjectPropertyName")
private var _Grade: ImageVector? = null
