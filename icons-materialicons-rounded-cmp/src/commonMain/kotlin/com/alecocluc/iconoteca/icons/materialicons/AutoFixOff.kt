package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.AutoFixOff: ImageVector
    get() {
        if (_AutoFixOff != null) {
            return _AutoFixOff!!
        }
        _AutoFixOff = ImageVector.Builder(
            name = "AutoFixOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(22f, 3.55f)
                lineToRelative(-1.06f, -0.49f)
                lineTo(20.45f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.91f, 0f)
                lineToRelative(-0.49f, 1.06f)
                lineToRelative(-1.05f, 0.49f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.91f)
                lineToRelative(1.06f, 0.49f)
                lineToRelative(0.49f, 1.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.91f, 0f)
                lineToRelative(0.49f, -1.06f)
                lineTo(22f, 4.45f)
                curveToRelative(0.39f, -0.17f, 0.39f, -0.73f, 0f, -0.9f)
                close()
                moveToRelative(-7.83f, 4.87f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(-1.46f, 1.46f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(2.17f, -2.17f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineToRelative(-2.83f, -2.83f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineToRelative(-2.17f, 2.17f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(1.47f, -1.45f)
                close()
                moveTo(2.1f, 4.93f)
                lineToRelative(6.36f, 6.36f)
                lineToRelative(-6.17f, 6.17f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                lineToRelative(2.83f, 2.83f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineToRelative(6.17f, -6.17f)
                lineToRelative(6.36f, 6.36f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(3.51f, 3.51f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                curveToRelative(-0.39f, 0.4f, -0.39f, 1.03f, 0f, 1.42f)
                close()
            }
        }.build()
        return _AutoFixOff!!
    }

@Suppress("ObjectPropertyName")
private var _AutoFixOff: ImageVector? = null
