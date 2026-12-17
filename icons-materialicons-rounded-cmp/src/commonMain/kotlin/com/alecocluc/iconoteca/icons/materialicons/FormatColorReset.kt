package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.FormatColorReset: ImageVector
    get() {
        if (_FormatColorReset != null) {
            return _FormatColorReset!!
        }
        _FormatColorReset = ImageVector.Builder(
            name = "FormatColorReset",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 14f)
                curveToRelative(0f, -3.09f, -3.6f, -7.88f, -5.23f, -9.87f)
                arcToRelative(1f, 1f, 0f, false, false, -1.55f, 0f)
                curveToRelative(-0.46f, 0.57f, -1.08f, 1.36f, -1.73f, 2.27f)
                lineToRelative(8.44f, 8.44f)
                curveToRelative(0.04f, -0.28f, 0.07f, -0.56f, 0.07f, -0.84f)
                close()
                moveToRelative(1.29f, 5.01f)
                lineTo(6.12f, 5.84f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                lineToRelative(2.61f, 2.61f)
                curveTo(6.55f, 11.33f, 6f, 12.79f, 6f, 14f)
                curveToRelative(0f, 3.31f, 2.69f, 6f, 6f, 6f)
                curveToRelative(1.52f, 0f, 2.9f, -0.57f, 3.95f, -1.5f)
                lineToRelative(1.92f, 1.92f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                curveToRelative(0.4f, -0.38f, 0.4f, -1.02f, 0.01f, -1.41f)
                close()
            }
        }.build()
        return _FormatColorReset!!
    }

@Suppress("ObjectPropertyName")
private var _FormatColorReset: ImageVector? = null
