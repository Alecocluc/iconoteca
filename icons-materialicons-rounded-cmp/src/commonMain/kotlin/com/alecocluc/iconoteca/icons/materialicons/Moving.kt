package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Moving: ImageVector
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
                moveTo(2.7f, 17.29f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineTo(8.7f, 12.7f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 1.41f, 0f)
                lineToRelative(1.17f, 1.17f)
                arcToRelative(3f, 3f, 0f, false, false, 4.24f, 0f)
                lineTo(19.7f, 9.7f)
                lineToRelative(1.44f, 1.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.85f, -0.35f)
                verticalLineTo(6.5f)
                arcToRelative(0.48f, 0.48f, 0f, false, false, -0.49f, -0.5f)
                horizontalLineToRelative(-4.29f)
                curveToRelative(-0.45f, 0f, -0.67f, 0.54f, -0.35f, 0.85f)
                lineToRelative(1.44f, 1.44f)
                lineToRelative(-4.17f, 4.17f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, -1.41f, 0f)
                lineToRelative(-1.17f, -1.17f)
                arcToRelative(3f, 3f, 0f, false, false, -4.24f, 0f)
                lineTo(2.7f, 15.88f)
                curveToRelative(-0.38f, 0.39f, -0.38f, 1.03f, 0f, 1.41f)
                close()
            }
        }.build()
        return _Moving!!
    }

@Suppress("ObjectPropertyName")
private var _Moving: ImageVector? = null
