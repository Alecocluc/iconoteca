package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.RemoveDone: ImageVector
    get() {
        if (_RemoveDone != null) {
            return _RemoveDone!!
        }
        _RemoveDone = ImageVector.Builder(
            name = "RemoveDone",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.14f, 2.69f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(9.67f, 9.67f)
                lineToRelative(-1.41f, 1.41f)
                lineToRelative(-3.54f, -3.53f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                lineToRelative(4.24f, 4.24f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(2.12f, -2.12f)
                lineToRelative(5.89f, 5.89f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(5.55f, 2.69f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                close()
                moveToRelative(13.91f, 9.67f)
                lineToRelative(4.24f, -4.24f)
                arcToRelative(0.999f, 0.999f, 0f, false, false, -0.01f, -1.42f)
                curveToRelative(-0.39f, -0.38f, -1.02f, -0.38f, -1.41f, 0.01f)
                lineToRelative(-4.24f, 4.24f)
                lineToRelative(1.42f, 1.41f)
                close()
                moveTo(16.64f, 6.7f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineToRelative(-1.42f, 1.42f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(1.42f, -1.42f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                close()
                moveTo(1.79f, 13.06f)
                lineToRelative(4.95f, 4.95f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(-4.95f, -4.95f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                close()
            }
        }.build()
        return _RemoveDone!!
    }

@Suppress("ObjectPropertyName")
private var _RemoveDone: ImageVector? = null
