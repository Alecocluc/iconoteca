package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Moving: ImageVector
    get() {
        if (_Moving != null) {
            return _Moving!!
        }
        _Moving = ImageVector.Builder(
            name = "Moving",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.71f, 9.71f)
                lineTo(22f, 12f)
                verticalLineTo(6f)
                horizontalLineToRelative(-6f)
                lineToRelative(2.29f, 2.29f)
                lineToRelative(-4.17f, 4.17f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, -1.41f, 0f)
                lineToRelative(-1.17f, -1.17f)
                arcToRelative(3f, 3f, 0f, false, false, -4.24f, 0f)
                lineTo(2f, 16.59f)
                lineTo(3.41f, 18f)
                lineToRelative(5.29f, -5.29f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 1.41f, 0f)
                lineToRelative(1.17f, 1.17f)
                arcToRelative(3f, 3f, 0f, false, false, 4.24f, 0f)
                lineToRelative(4.19f, -4.17f)
                close()
            }
        }.build()
        return _Moving!!
    }

@Suppress("ObjectPropertyName")
private var _Moving: ImageVector? = null
