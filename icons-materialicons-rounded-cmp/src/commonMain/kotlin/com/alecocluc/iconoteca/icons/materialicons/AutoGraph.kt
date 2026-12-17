package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.AutoGraph: ImageVector
    get() {
        if (_AutoGraph != null) {
            return _AutoGraph!!
        }
        _AutoGraph = ImageVector.Builder(
            name = "AutoGraph",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.06f, 9.94f)
                lineTo(13f, 9.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.91f)
                lineToRelative(1.06f, -0.49f)
                lineToRelative(0.49f, -1.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.91f, 0f)
                lineToRelative(0.49f, 1.06f)
                lineToRelative(1.05f, 0.49f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.91f)
                lineToRelative(-1.06f, 0.49f)
                lineToRelative(-0.49f, 1.05f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.91f, 0f)
                lineToRelative(-0.48f, -1.06f)
                close()
                moveTo(4.45f, 13f)
                lineToRelative(0.49f, -1.06f)
                lineTo(6f, 11.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.91f)
                lineToRelative(-1.06f, -0.49f)
                lineTo(4.45f, 9f)
                arcToRelative(0.492f, 0.492f, 0f, false, false, -0.9f, 0f)
                lineToRelative(-0.49f, 1.06f)
                lineToRelative(-1.06f, 0.49f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.91f)
                lineToRelative(1.06f, 0.49f)
                lineToRelative(0.49f, 1.05f)
                curveToRelative(0.17f, 0.39f, 0.73f, 0.39f, 0.9f, 0f)
                close()
                moveToRelative(4.51f, -5.01f)
                lineToRelative(0.63f, -1.4f)
                lineToRelative(1.4f, -0.63f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.91f)
                lineToRelative(-1.4f, -0.63f)
                lineToRelative(-0.63f, -1.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.91f, 0f)
                lineToRelative(-0.63f, 1.4f)
                lineToRelative(-1.4f, 0.63f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.91f)
                lineToRelative(1.4f, 0.63f)
                lineToRelative(0.63f, 1.4f)
                curveToRelative(0.17f, 0.39f, 0.73f, 0.39f, 0.91f, 0f)
                close()
                moveToRelative(13.38f, 0.28f)
                arcToRelative(1f, 1f, 0f, false, false, -1.45f, 0.04f)
                lineToRelative(-6.39f, 7.18f)
                lineToRelative(-3.29f, -3.29f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineToRelative(-6.04f, 6.05f)
                curveToRelative(-0.41f, 0.41f, -0.41f, 1.09f, 0f, 1.5f)
                curveToRelative(0.41f, 0.41f, 1.09f, 0.41f, 1.5f, 0f)
                lineToRelative(5.25f, -5.26f)
                lineToRelative(3.25f, 3.25f)
                curveToRelative(0.41f, 0.41f, 1.07f, 0.39f, 1.45f, -0.04f)
                lineToRelative(7.17f, -8.07f)
                curveToRelative(0.35f, -0.39f, 0.33f, -0.99f, -0.04f, -1.36f)
                close()
            }
        }.build()
        return _AutoGraph!!
    }

@Suppress("ObjectPropertyName")
private var _AutoGraph: ImageVector? = null
